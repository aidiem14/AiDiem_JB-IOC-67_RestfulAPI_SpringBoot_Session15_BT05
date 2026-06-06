package springboot.milkteamanagement.service;

import springboot.milkteamanagement.model.dto.request.RoleUpdateRequest;
import springboot.milkteamanagement.model.dto.response.UserResponse;

public interface UserService {
    UserResponse getCurrentUser(String email);
    UserResponse updateFieldRole(Long id, RoleUpdateRequest request);
}
