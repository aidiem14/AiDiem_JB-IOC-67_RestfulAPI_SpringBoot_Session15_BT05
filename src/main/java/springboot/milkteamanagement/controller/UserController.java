package springboot.milkteamanagement.controller;

import org.springframework.web.bind.annotation.*;
import springboot.milkteamanagement.model.dto.request.RoleUpdateRequest;
import springboot.milkteamanagement.model.dto.response.UserResponse;
import springboot.milkteamanagement.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public UserResponse getMyProfile(Principal principal) {
        return userService.getCurrentUser(principal.getName());
    }

    @PutMapping("/{id}/role")
    public UserResponse changeUserRole(@PathVariable Long id, @RequestBody RoleUpdateRequest request) {
        return userService.updateFieldRole(id, request);
    }
}
