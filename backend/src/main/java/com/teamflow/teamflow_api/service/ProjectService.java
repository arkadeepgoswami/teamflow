package com.teamflow.teamflow_api.service;

import com.teamflow.teamflow_api.dto.ProjectRequest;
import com.teamflow.teamflow_api.exception.ResourceNotFoundException;

import com.teamflow.teamflow_api.model.Project;
import com.teamflow.teamflow_api.repository.ProjectRepository;
import com.teamflow.teamflow_api.repository.TaskRepository;
import com.teamflow.teamflow_api.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    public ProjectService(
            ProjectRepository projectRepository,
            UserRepository userRepository,
            TaskRepository taskRepository) {

        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
    }

    public Project createProject(ProjectRequest request) {

        validateUsers(request.ownerId(), request.memberIds());

        Project project = new Project();

        project.setName(request.name().trim());
        project.setDescription(request.description());
        project.setStatus(request.status());
        project.setOwnerId(request.ownerId());

        List<String> members = new ArrayList<>();

        if (request.memberIds() != null) {
            members.addAll(request.memberIds());
        }

        if (!members.contains(request.ownerId())) {
            members.add(request.ownerId());
        }

        project.setMemberIds(members);

        LocalDateTime now = LocalDateTime.now();

        project.setCreatedAt(now);
        project.setUpdatedAt(now);

        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public List<Project> getProjectsByOwner(String ownerId) {

        return projectRepository.findByOwnerId(ownerId);
    }

    public Project getProjectById(String id) {

        return projectRepository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Project not found with id: " + id
                )
            );
    }

    public Project updateProject(
            String id,
            ProjectRequest request) {

        Project project = getProjectById(id);

        validateUsers(request.ownerId(), request.memberIds());

        project.setName(request.name().trim());
        project.setDescription(request.description());
        project.setStatus(request.status());
        project.setOwnerId(request.ownerId());

        List<String> members = new ArrayList<>();

        if (request.memberIds() != null) {
            members.addAll(request.memberIds());
        }

        if (!members.contains(request.ownerId())) {
            members.add(request.ownerId());
        }

        project.setMemberIds(members);
        project.setUpdatedAt(LocalDateTime.now());

        return projectRepository.save(project);
    }

    public void deleteProject(String id) {

        Project project = getProjectById(id);

        //deleting a project also deletes its associated tasks.
        taskRepository.deleteByProjectId(id);

        projectRepository.delete(project);
    }

    private void validateUsers(
            String ownerId,
            List<String> memberIds) {

        if (!userRepository.existsById(ownerId)) {
            throw new ResourceNotFoundException(
                "Project owner not found: " + ownerId
            );
        }

        if (memberIds != null) {

            for (String memberId : memberIds) {

                if (!userRepository.existsById(memberId)) {
                    throw new ResourceNotFoundException(
                        "Project member not found: " + memberId
                    );
                }
            }
        }
    }
}