package uz.pdp.authservice.controller.scheme;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TokenResponseScheme {
    private String accessToken;
    private String refreshToken;
}
