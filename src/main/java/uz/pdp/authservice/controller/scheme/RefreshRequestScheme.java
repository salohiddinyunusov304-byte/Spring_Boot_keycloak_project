package uz.pdp.authservice.controller.scheme;

import lombok.Data;

@Data
public class RefreshRequestScheme {
    private String refreshToken;
    private String clientId;
    private Long personId;
    private String userId;
}

