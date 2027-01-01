package com.teamflow.teamflow_api.dto;

import com.teamflow.teamflow_api.model.enums.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRequest (

    @NotBlank(message = "Name is requied")
    String name,

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    String email,

    @NotNull(message = "Role is required")
    UserRole role
    
){}
