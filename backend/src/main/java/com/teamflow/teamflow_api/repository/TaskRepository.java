package com.teamflow.teamflow_api.repository;

import com.teamflow.teamflow_api.model.Task;
import com.teamflow.teamflow_api.model.enums.TaskStatus;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TaskRepository
        extends MongoRepository<Task, String> {

    List<Task> findByProjectId(String projectId);

    List<Task> findByAssignedTo(String userId);

    List<Task> findByProjectIdAndStatus(
        String projectId,
        TaskStatus status
    );

    long countByProjectId(String projectId);

    long deleteByProjectId(String projectId);
}