package uz.pdp.authservice.controller.scheme;

import lombok.Data;

@Data
public class LoginRequestScheme {
    private String phone;
    private String password;
}
