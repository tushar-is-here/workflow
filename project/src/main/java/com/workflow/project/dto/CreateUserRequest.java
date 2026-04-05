package com.workflow.project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class CreateUserRequest {

    @NotBlank
    private String name;

    @Email
    private String email;

    private String department;

    private Set<String> roles; // PM / USER
}
