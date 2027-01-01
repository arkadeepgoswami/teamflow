package com.teamflow.teamflow_api.service;

import com.teamflow.teamflow_api.dto.TaskRequest;
import com.teamflow.teamflow_api.dto.TaskStatusRequest;

import com.teamflow.teamflow_api.exception.ResourceNotFoundException;

import com.teamflow.teamflow_api.model.Project;
import com.teamflow.teamflow_api.model.Task;

import com.teamflow.teamflow_api.repository.ProjectRepository;
import com.teamflow.teamflow_api.repository.TaskRepository;
import com.teamflow.teamflow_api.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import com.teamflow.teamflow_api.model.enums.TaskStatus;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public TaskService(
            TaskRepository taskRepository,
            ProjectRepository projectRepository,
            UserRepository userRepository) {

        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    public Task createTask(TaskRequest request) {

        validateTaskReferences(
            request.projectId(),
            request.assignedTo()
        );

        Task task = new Task();

        task.setProjectId(request.projectId());
        task.setTitle(request.title().trim());
        task.setDescription(request.description());
        task.setStatus(request.status());
        task.setPriority(request.priority());
        task.setAssignedTo(request.assignedTo());
        task.setDueDate(request.dueDate());

        LocalDateTime now = LocalDateTime.now();

        task.setCreatedAt(now);
        task.setUpdatedAt(now);

        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {

        return taskRepository.findAll();
    }

    public List<Task> getTasksByProject(String projectId) {

        if (!projectRepository.existsById(projectId)) {
            throw new ResourceNotFoundException(
                "Project not found: " + projectId
            );
        }

        return taskRepository.findByProjectId(projectId);
    }

    public List<Task> getTasksByAssignee(String userId) {

        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException(
                "User not found: " + userId
            );
        }

        return taskRepository.findByAssignedTo(userId);
    }

    public Task getTaskById(String id) {

        return taskRepository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Task not found with id: " + id
                )
            );
    }

    public Task updateTask(String id, TaskRequest request) {

        Task task = getTaskById(id);

        validateTaskReferences(
            request.projectId(),
            request.assignedTo()
        );

        task.setProjectId(request.projectId());
        task.setTitle(request.title().trim());
        task.setDescription(request.description());
        task.setStatus(request.status());
        task.setPriority(request.priority());
        task.setAssignedTo(request.assignedTo());
        task.setDueDate(request.dueDate());

        task.setUpdatedAt(LocalDateTime.now());

        return taskRepository.save(task);
    }

    public Task updateTaskStatus(
            String id,
            TaskStatusRequest request) {

        Task task = getTaskById(id);

        task.setStatus(request.status());
        task.setUpdatedAt(LocalDateTime.now());

        return taskRepository.save(task);
    }

    public List<Task> getTasksByProjectAndStatus(
            String projectId,
            TaskStatus status) {

        if (!projectRepository.existsById(projectId)) {
            throw new ResourceNotFoundException(
                "Project not found: " + projectId
            );
        }

        return taskRepository.findByProjectIdAndStatus(
            projectId,
            status
        );
    }

    public void deleteTask(String id) {

        Task task = getTaskById(id);

        taskRepository.delete(task);
    }

    private void validateTaskReferences(
            String projectId,
            String assignedTo) {

        Project project = projectRepository.findById(projectId)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Project not found: " + projectId
                )
            );

        if (assignedTo != null && !assignedTo.isBlank()) {

            if (!userRepository.existsById(assignedTo)) {
                throw new ResourceNotFoundException(
                    "Assigned user not found: " + assignedTo
                );
            }

            if (!project.getMemberIds().contains(assignedTo)) {
                throw new IllegalArgumentException(
                    "Assigned user is not a member of this project"
                );
            }
        }
    }
}