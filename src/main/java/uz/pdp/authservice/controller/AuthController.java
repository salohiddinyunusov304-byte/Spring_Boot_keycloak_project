package uz.pdp.authservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.pdp.authservice.controller.scheme.*;
import uz.pdp.authservice.service.dto.LoginCommand;
import uz.pdp.authservice.service.dto.RefreshCommand;
import uz.pdp.authservice.service.dto.RegisterCommand;
import uz.pdp.authservice.service.dto.TokenDto;
import uz.pdp.authservice.service.AuthService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public TokenResponseScheme register(
            @RequestBody RegisterRequestScheme request
    ) {
        TokenDto dto = authService.register(
                new RegisterCommand(request.getPhone())
        );

        return new TokenResponseScheme(
                dto.getAccessToken(),
                dto.getRefreshToken()
        );
    }

    @PostMapping("/login")
    public TokenResponseScheme login(
            @RequestBody LoginRequestScheme request
    ) {
        TokenDto dto = authService.login(
                new LoginCommand(
                        request.getPhone(),
                        request.getPassword()
                )
        );

        return new TokenResponseScheme(
                dto.getAccessToken(),
                dto.getRefreshToken()
        );
    }

    @PostMapping("/refresh")
    public RefreshResponseScheme refresh(
            @RequestBody RefreshRequestScheme request
    ) {
        TokenDto dto = authService.refresh(
                new RefreshCommand(
                        request.getRefreshToken(),
                        request.getClientId(),
                        request.getPersonId(),
                        request.getUserId()
                )
        );

        return new RefreshResponseScheme(
                dto.getAccessToken(),
                dto.getRefreshToken(),
                request.getClientId(),
                request.getPersonId(),
                request.getUserId()
        );
    }
}
