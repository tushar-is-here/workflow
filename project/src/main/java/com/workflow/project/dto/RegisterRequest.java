package com.workflow.project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    @NotBlank
    private String companyName;

    @NotBlank
    private String adminName;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String gstNumber;

    private String department;

    @Size(min = 6)
    private String password;
}
