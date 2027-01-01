package com.teamflow.teamflow_api.controller;

import com.teamflow.teamflow_api.dto.ProjectRequest;
import com.teamflow.teamflow_api.model.Project;
import com.teamflow.teamflow_api.service.ProjectService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public ResponseEntity<Project> createProject(
            @Valid @RequestBody ProjectRequest request) {

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(projectService.createProject(request));
    }

    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {

        return ResponseEntity.ok(
            projectService.getAllProjects()
        );
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Project>> getProjectsByOwner(
            @PathVariable String ownerId) {

        return ResponseEntity.ok(
            projectService.getProjectsByOwner(ownerId)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(
            @PathVariable String id) {

        return ResponseEntity.ok(
            projectService.getProjectById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(
            @PathVariable String id,
            @Valid @RequestBody ProjectRequest request) {

        return ResponseEntity.ok(
            projectService.updateProject(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(
            @PathVariable String id) {

        projectService.deleteProject(id);

        return ResponseEntity.noContent().build();
    }
}
