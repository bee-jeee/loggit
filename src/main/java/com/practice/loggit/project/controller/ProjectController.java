package com.practice.loggit.project.controller;

import com.practice.loggit.global.security.CurrentUserId;
import com.practice.loggit.project.dto.ProjectCreateRequest;
import com.practice.loggit.project.dto.ProjectResponse;
import com.practice.loggit.project.entity.ProjectStatus;
import com.practice.loggit.project.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<ProjectResponse> create(@CurrentUserId Long userId, @Valid @RequestBody ProjectCreateRequest request){
        ProjectResponse response = projectService.create(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<ProjectResponse> getMyProjects(
            @CurrentUserId Long userId,
            @RequestParam(required = false) ProjectStatus status) {
        return projectService.getMyProjects(userId, status);
    }
}
