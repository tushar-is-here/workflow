package com.workflow.project.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class UserDto {

    private String id;

    private String name;

    private String email;

    private String department;

    private Set<String> roles;
}
