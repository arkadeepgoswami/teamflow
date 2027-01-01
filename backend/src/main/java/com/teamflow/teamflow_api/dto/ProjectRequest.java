package com.teamflow.teamflow_api.dto;

import java.util.List;

import com.teamflow.teamflow_api.model.enums.ProjectStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProjectRequest(

    @NotBlank(message = "Project name is required")
    @Size(max = 100, message = "Project name cannot exceed 100 characters")
    String name,

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    String description,

    @NotNull(message = "Project status is required")
    ProjectStatus status,

    @NotBlank(message = "Owner ID is required")
    String ownerId,

    List<String> memberIds

) {}
