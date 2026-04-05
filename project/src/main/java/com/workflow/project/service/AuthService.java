package com.workflow.project.service;

import com.workflow.project.context.TenantContext;
import com.workflow.project.dto.*;
import com.workflow.project.entity.Role;
import com.workflow.project.entity.Tenant;
import com.workflow.project.entity.User;
import com.workflow.project.exception.WorkflowException;
import com.workflow.project.repository.RoleRepository;
import com.workflow.project.repository.TenantRepository;
import com.workflow.project.repository.UserRepository;
import com.workflow.project.security.CustomUserDetails;
import com.workflow.project.security.JwtUtil;
import com.workflow.project.util.PasswordUtil;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final TenantRepository tenantRepo;
    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public void registerTenant(RegisterRequest request) {

        if (request.getCompanyName() == null || request.getCompanyName().isEmpty()) {
            throw new WorkflowException(
                    "Company name is required",
                    "VALIDATION_ERROR",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (request.getGstNumber() == null || request.getGstNumber().isEmpty()) {
            throw new WorkflowException(
                    "GST number is required",
                    "VALIDATION_ERROR",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (request.getEmail() == null || request.getEmail().isEmpty()) {
            throw new WorkflowException(
                    "Company email is required",
                    "VALIDATION_ERROR",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (tenantRepo.existsByGstNumber(request.getGstNumber())) {
            throw new WorkflowException(
                    "Tenant already registered with this GST number",
                    "TENANT_ALREADY_EXISTS",
                    HttpStatus.CONFLICT
            );
        }

        if (tenantRepo.existsByEmail(request.getEmail())) {
            throw new WorkflowException(
                    "Tenant already registered with this email",
                    "TENANT_ALREADY_EXISTS",
                    HttpStatus.CONFLICT
            );
        }

        // Create Tenant
        Tenant tenant = new Tenant();
        tenant.setId(UUID.randomUUID().toString());
        tenant.setName(request.getCompanyName());
        tenant.setEmail(request.getEmail());
        tenant.setGstNumber(request.getGstNumber());
        tenant.setPlan("FREE");

        tenantRepo.save(tenant);

        // Ensure Roles
        Role adminRole = getOrCreateRole();

        // Create Admin User
        User user = new User();
        user.setId(UUID.randomUUID().toString());
        user.setName(request.getAdminName());
        user.setEmail(request.getEmail());
        user.setDepartment(request.getDepartment());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setTenantId(tenant.getId());
        user.setRoles(Set.of(adminRole));
        user.setIsFirstLogin(false);

        userRepo.save(user);
    }

    public AuthResponse login(LoginRequest request) {

        User user;

        if (request.getTenantId() != null) {
            user = userRepo.findByEmailAndTenantId(
                    request.getEmail(),
                    request.getTenantId()
            ).orElseThrow(() -> new RuntimeException("User not found"));
        } else {
            user = userRepo.findByEmail(request.getEmail())
                    .orElseThrow(() -> new RuntimeException("User not found"));
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user);

        return new AuthResponse(
                token,
                user.getIsFirstLogin(),
                UserMapper.toDto(user)
        );
    }

    private Role getOrCreateRole() {
        return roleRepo.findByName("ADMIN")
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setName("ADMIN");
                    return roleRepo.save(role);
                });
    }

    public void changePassword(ChangePasswordRequest request) {

        CustomUserDetails userDetails =
                (CustomUserDetails) SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getPrincipal();

        String userId = userDetails.getUserId();

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Validate old password
        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new RuntimeException("Old password is incorrect");
        }

        // Prevent same password reuse
        if (passwordEncoder.matches(request.getNewPassword(), user.getPassword())) {
            throw new RuntimeException("New password cannot be same as old password");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        user.setIsFirstLogin(false);

        userRepo.save(user);
    }

    @Transactional
    public void createUser(CreateUserRequest request) {

        String tenantId = TenantContext.getTenantId(); // from JWT

        if (userRepo.existsByEmailAndTenantId(request.getEmail(), tenantId)) {
            throw new WorkflowException(
                    "User already exists",
                    "USER_ALREADY_EXISTS",
                    HttpStatus.CONFLICT
            );
        }

        // Generate temp password
        String tempPassword = PasswordUtil.generateTempPassword();

        // Fetch roles
        Set<Role> roles = new HashSet<>(roleRepo.findByNameIn(request.getRoles()));

        // Create user
        User user = new User();
        user.setId(UUID.randomUUID().toString());
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setDepartment(request.getDepartment());
        user.setPassword(passwordEncoder.encode(tempPassword));
        user.setTenantId(tenantId);
        user.setRoles(roles);

        // 🔥 IMPORTANT
        user.setIsFirstLogin(true);

        userRepo.save(user);

        // TODO: Send email (later)
        System.out.println("TEMP PASSWORD: " + tempPassword);
    }
}
