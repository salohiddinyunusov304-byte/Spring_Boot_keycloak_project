package uz.pdp.authservice.client;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import uz.pdp.authservice.config.KeycloakProperties;
import uz.pdp.authservice.service.dto.TokenDto;

import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class KeycloakClient {

    private final RestTemplate restTemplate;
    private final KeycloakProperties props;

    // Admin token olish
    private String getAdminToken() {
        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("client_id", "admin-cli");
        map.add("username", props.getAdmin().getUsername());
        map.add("password", props.getAdmin().getPassword());
        map.add("grant_type", "password");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> entity =
                new HttpEntity<>(map, headers);

        Map<String, Object> response = restTemplate.postForObject(
                props.getServerUrl()
                        + "/realms/master/protocol/openid-connect/token",
                entity,
                Map.class
        );

        return (String) response.get("access_token");
    }

    // User yaratish
    public void createUser(String phone) {
        String adminToken = getAdminToken();

        Map<String, Object> user = new HashMap<>();
        user.put("username", phone);
        user.put("enabled", true);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(adminToken);

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(user, headers);

        restTemplate.postForObject(
                props.getServerUrl()
                        + "/admin/realms/"
                        + props.getRealm()
                        + "/users",
                entity,
                Void.class
        );
    }

    // Token olish
    public TokenDto getToken(String username, String password) {
        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("grant_type", "password");
        map.add("client_id", props.getClientId());
        map.add("client_secret", props.getClientSecret());
        map.add("username", username);
        map.add("password", password);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> entity =
                new HttpEntity<>(map, headers);

        Map<String, Object> response = restTemplate.postForObject(
                props.getServerUrl()
                        + "/realms/"
                        + props.getRealm()
                        + "/protocol/openid-connect/token",
                entity,
                Map.class
        );

        return new TokenDto(
                (String) response.get("access_token"),
                (String) response.get("refresh_token")
        );
    }

    // Refresh token
    public TokenDto refreshToken(String refreshToken) {
        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("grant_type", "refresh_token");
        map.add("client_id", props.getClientId());
        map.add("client_secret", props.getClientSecret());
        map.add("refresh_token", refreshToken);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> entity =
                new HttpEntity<>(map, headers);

        Map<String, Object> response = restTemplate.postForObject(
                props.getServerUrl()
                        + "/realms/"
                        + props.getRealm()
                        + "/protocol/openid-connect/token",
                entity,
                Map.class
        );

        return new TokenDto(
                (String) response.get("access_token"),
                (String) response.get("refresh_token")
        );
    }
}
