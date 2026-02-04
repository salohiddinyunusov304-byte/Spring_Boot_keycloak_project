package uz.pdp.authservice.service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RefreshCommand {
    private String refreshToken;
    private String clientId;
    private Long personId;
    private String userId;
}
