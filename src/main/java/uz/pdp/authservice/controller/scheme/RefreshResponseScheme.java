package uz.pdp.authservice.controller.scheme;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RefreshResponseScheme {
    private String accessToken;
    private String refreshToken;
    private String clientId;
    private Long personId;
    private String userId;
}
