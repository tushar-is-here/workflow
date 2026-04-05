package com.workflow.project.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class UpdateUserRequest {

    private String name;

    private String department;

    private Boolean isActive;

    private Set<String> roles;
}
