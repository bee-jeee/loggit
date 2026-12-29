package com.practice.loggit.project.dto;

import com.practice.loggit.project.entity.Project;
import com.practice.loggit.project.entity.ProjectStatus;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ProjectResponse {
    private final String name;
    private final String repoUrl;
    private final Long id;
    private final ProjectStatus status;
    private final LocalDateTime createdAt;


    private ProjectResponse(Project project){
        this.name = project.getName();
        this.repoUrl = project.getRepoUrl();
        this.id = project.getId();
        this.status = project.getStatus();
        this.createdAt = project.getCreatedAt();
    }

    public static ProjectResponse from(Project project){
        return new ProjectResponse(project);
    }
}
