
package com.ems.employee_management_system.controller;

import com.ems.employee_management_system.dto.UserRegisterRequest;
import com.ems.employee_management_system.dto.UserResponse;
import com.ems.employee_management_system.entity.User;
import com.ems.employee_management_system.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.ems.employee_management_system.dto.LoginRequest;
import com.ems.employee_management_system.dto.LoginResponse;
import com.ems.employee_management_system.security.JwtService;
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    // User Registration API
    @PostMapping("/register")
    public UserResponse registerUser(
            @Valid @RequestBody UserRegisterRequest request) {

        User user = userService.registerUser(request);

        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getEnabled(),
                user.getCreatedAt()
        );
    }

    @PostMapping("/login")
    public LoginResponse loginUser(@Valid @RequestBody LoginRequest request) {

        User user = userService.loginUser(request);

        String token = jwtService.generateToken(user.getEmail());

        return new LoginResponse(
                token,
                "Bearer",
                user.getEmail()
        );
    }

}
