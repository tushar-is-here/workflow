package com.workflow.project.controller;

import com.workflow.project.dto.*;
import com.workflow.project.entity.User;
import com.workflow.project.security.JwtUtil;
import com.workflow.project.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Register new tenant")
    @PostMapping("/register-tenant")
    public ResponseEntity<ApiResponse<User>> register(@RequestBody RegisterRequest request) {
        User user = authService.registerTenant(request);
        return ResponseEntity.ok(
                new ApiResponse<>(true, user, "Tenant registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(
                new ApiResponse<>(true, authService.login(request), "Login successful")
        );
    }

    @PostMapping("/change-password")
    public ResponseEntity<ApiResponse<String>> changePassword(
            @Valid @RequestBody ChangePasswordRequest request) {
        authService.changePassword(request);
        return ResponseEntity.ok(
                new ApiResponse<>(true, null, "Password updated successfully")
        );
    }

    @PostMapping("/admin/create-user")
    public ResponseEntity<ApiResponse<String>> createUser(@RequestBody CreateUserRequest request) {
        authService.createUser(request);
        return ResponseEntity.ok(
                new ApiResponse<>(true, null, "User created successfully")
        );
    }
}
