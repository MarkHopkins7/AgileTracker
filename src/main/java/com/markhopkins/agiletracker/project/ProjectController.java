package com.markhopkins.agiletracker.project;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.markhopkins.agiletracker.project.dto.ProjectRequest;
import com.markhopkins.agiletracker.project.dto.ProjectResponse;
import com.markhopkins.agiletracker.validation.OnCreate;
import com.markhopkins.agiletracker.validation.OnUpdate;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@AllArgsConstructor
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService projectService;

    @GetMapping
    public ResponseEntity<List<ProjectResponse>> findProjectsByKeyword(
            @RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(projectService.findProjectsByKeyword(keyword));
    }

    @GetMapping("/owner/{id}")
    public ResponseEntity<List<ProjectResponse>> findProjectsByOwnerId(@PathVariable Long id) {
        return ResponseEntity.ok(projectService.findProjectsByOwnerId(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> FindProjectById(@PathVariable Long id) {
        return ResponseEntity.ok(projectService.findProjectById(id));
    }

    @PostMapping()
    public ResponseEntity<ProjectResponse> createProject(
            @RequestBody @Validated(OnCreate.class) ProjectRequest request) {
        ProjectResponse response = projectService.createProject(request);
        return ResponseEntity.created(URI.create("/api/projects/" + response.getId())).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProject(@PathVariable Long id,
            @RequestBody @Validated(OnUpdate.class) ProjectRequest request) {
        return ResponseEntity.ok(projectService.updateProject(id, request));
    }
}
