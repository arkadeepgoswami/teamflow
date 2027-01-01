package com.teamflow.teamflow_api.controller;

import com.teamflow.teamflow_api.dto.TaskRequest;
import com.teamflow.teamflow_api.dto.TaskStatusRequest;

import com.teamflow.teamflow_api.model.Task;
import com.teamflow.teamflow_api.model.enums.TaskStatus;

import com.teamflow.teamflow_api.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<Task> createTask(
            @Valid @RequestBody TaskRequest request) {

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(taskService.createTask(request));
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {

        return ResponseEntity.ok(
            taskService.getAllTasks()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(
            @PathVariable String id) {

        return ResponseEntity.ok(
            taskService.getTaskById(id)
        );
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<Task>> getTasksByProject(
            @PathVariable String projectId) {

        return ResponseEntity.ok(
            taskService.getTasksByProject(projectId)
        );
    }

    @GetMapping("/assignee/{userId}")
    public ResponseEntity<List<Task>> getTasksByAssignee(
            @PathVariable String userId) {

        return ResponseEntity.ok(
            taskService.getTasksByAssignee(userId)
        );
    }

    @GetMapping("/project/{projectId}/status/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(
            @PathVariable String projectId,
            @PathVariable TaskStatus status) {

        return ResponseEntity.ok(
            taskService.getTasksByProjectAndStatus(
                projectId,
                status
            )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable String id,
            @Valid @RequestBody TaskRequest request) {

        return ResponseEntity.ok(
            taskService.updateTask(id, request)
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Task> updateTaskStatus(
            @PathVariable String id,
            @Valid @RequestBody TaskStatusRequest request) {

        return ResponseEntity.ok(
            taskService.updateTaskStatus(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable String id) {

        taskService.deleteTask(id);

        return ResponseEntity.noContent().build();
    }
}