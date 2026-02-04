package uz.pdp.authservice.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.authservice.client.KeycloakClient;
import uz.pdp.authservice.service.dto.LoginCommand;
import uz.pdp.authservice.service.dto.RefreshCommand;
import uz.pdp.authservice.service.dto.RegisterCommand;
import uz.pdp.authservice.service.dto.TokenDto;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final KeycloakClient keycloakClient;

    // Phone orqali login
    public TokenDto login(LoginCommand command) {
        return keycloakClient.getToken(
                command.getPhone(),
                command.getPassword()
        );
    }

    // Refresh va qo‘shimcha paramlar bilan
    public TokenDto refresh(RefreshCommand command) {
        return keycloakClient.refreshToken(command.getRefreshToken());
    }

    // User yaratish va token olish
    public TokenDto register(RegisterCommand command) {
        keycloakClient.createUser(command.getPhone());
        return keycloakClient.getToken(command.getPhone(), "123456");
    }
}


