package com.workflow.project.controller;

import com.workflow.project.dto.*;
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
    private final JwtUtil jwtUtil;

    @Operation(summary = "Register new tenant")
    @PostMapping("/register-tenant")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        authService.registerTenant(request);
        return ResponseEntity.ok("Tenant registered");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(
            @Valid @RequestBody ChangePasswordRequest request) {
        authService.changePassword(request);
        return ResponseEntity.ok("Password updated successfully");
    }

    @PostMapping("/admin/create-user")
    public ResponseEntity<?> createUser(@RequestBody CreateUserRequest request) {
        authService.createUser(request);
        return ResponseEntity.ok("User created successfully");
    }
}
