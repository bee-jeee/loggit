package com.practice.loggit.project.repository;

import com.practice.loggit.project.entity.Project;
import com.practice.loggit.project.entity.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project,Long> {
    List<Project> findByOwnerIdOrderByCreatedAtDesc(Long ownerId);
    List<Project> findByOwnerIdAndStatusOrderByCreatedAtDesc(Long ownerId, ProjectStatus status);
}
