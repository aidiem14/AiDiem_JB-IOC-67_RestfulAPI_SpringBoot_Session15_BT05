package springboot.milkteamanagement.controller;

import org.springframework.web.bind.annotation.*;
import springboot.milkteamanagement.model.dto.request.LoginRequest;
import springboot.milkteamanagement.model.dto.request.RegisterRequest;
import springboot.milkteamanagement.model.dto.response.TokenResponse;
import springboot.milkteamanagement.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public TokenResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
