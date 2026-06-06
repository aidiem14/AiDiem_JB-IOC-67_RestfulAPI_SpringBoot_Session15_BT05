package springboot.milkteamanagement.service.impl;

import org.springframework.stereotype.Service;
import springboot.milkteamanagement.model.dto.request.RoleUpdateRequest;
import springboot.milkteamanagement.model.dto.response.UserResponse;
import springboot.milkteamanagement.model.entity.User;
import springboot.milkteamanagement.repository.UserRepository;
import springboot.milkteamanagement.service.UserService;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse getCurrentUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thông tin tài khoản hiện tại."));
        return mapToUserResponse(user);
    }

    @Override
    public UserResponse updateFieldRole(Long id, RoleUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng có ID: " + id));
        user.setRole(request.getRole());
        User updatedUser = userRepository.save(user);

        return mapToUserResponse(updatedUser);
    }

    private UserResponse mapToUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
    }
}
