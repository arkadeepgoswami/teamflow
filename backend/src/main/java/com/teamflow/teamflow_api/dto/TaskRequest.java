package com.teamflow.teamflow_api.dto;

import java.time.LocalDate;

import com.teamflow.teamflow_api.model.enums.TaskPriority;
import com.teamflow.teamflow_api.model.enums.TaskStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TaskRequest(

    @NotBlank(message = "Project ID is required")
    String projectId,

    @NotBlank(message = "Task title is required")
    @Size(max = 150, message = "Task title cannot exceed 150 characters")
    String title,

    String description,

    @NotNull(message = "Task status is required")
    TaskStatus status,

    @NotNull(message = "Priority is required")
    TaskPriority priority,

    String assignedTo,

    LocalDate dueDate

) {}