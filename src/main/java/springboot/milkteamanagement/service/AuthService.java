package springboot.milkteamanagement.service;

import springboot.milkteamanagement.model.dto.request.LoginRequest;
import springboot.milkteamanagement.model.dto.request.RegisterRequest;
import springboot.milkteamanagement.model.dto.response.TokenResponse;

public interface AuthService {
    String register(RegisterRequest request);
    TokenResponse login(LoginRequest request);
}
