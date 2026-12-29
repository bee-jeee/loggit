package com.practice.loggit.project.service;

import com.practice.loggit.global.exception.BusinessException;
import com.practice.loggit.global.exception.ErrorCode;
import com.practice.loggit.project.dto.ProjectCreateRequest;
import com.practice.loggit.project.dto.ProjectResponse;
import com.practice.loggit.project.entity.Project;
import com.practice.loggit.project.entity.ProjectStatus;
import com.practice.loggit.project.repository.ProjectRepository;
import com.practice.loggit.user.entity.User;
import com.practice.loggit.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;

    @Transactional
    public ProjectResponse create(Long userId, ProjectCreateRequest request){

        User owner = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        Project project = Project.builder()
                .name(request.getName())
                .repoUrl(request.getRepoUrl())
                .owner(owner)
                .build();

        Project saved = projectRepository.save(project);
        return ProjectResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<ProjectResponse> getMyProjects(Long id, ProjectStatus status){

        List<Project> projects  = (status == null) ?
                projectRepository.findByOwnerIdOrderByCreatedAtDesc(id)
                : projectRepository.findByOwnerIdAndStatusOrderByCreatedAtDesc(id, status);

        return projects.stream().map(ProjectResponse::from).toList();
    }
}
