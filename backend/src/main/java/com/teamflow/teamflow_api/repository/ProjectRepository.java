package com.teamflow.teamflow_api.repository;

import com.teamflow.teamflow_api.model.Project;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ProjectRepository
        extends MongoRepository<Project, String> {

    List<Project> findByOwnerId(String ownerId);

    List<Project> findByMemberIdsContaining(String userId);
}