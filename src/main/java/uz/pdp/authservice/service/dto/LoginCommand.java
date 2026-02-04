package uz.pdp.authservice.service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginCommand {
    private String phone;
    private String password;
}
