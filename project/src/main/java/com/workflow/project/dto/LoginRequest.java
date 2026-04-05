package com.workflow.project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {

    @Email
    private String email;

    @NotBlank
    private String password;

    // Optional (recommended for multi-tenant login)
    private String tenantId;
}
