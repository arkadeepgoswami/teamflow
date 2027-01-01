package com.teamflow.teamflow_api.dto;

import com.teamflow.teamflow_api.model.enums.TaskStatus;

import jakarta.validation.constraints.NotNull;

public record TaskStatusRequest(

    @NotNull(message = "Task status is required")
    TaskStatus status

) {}
