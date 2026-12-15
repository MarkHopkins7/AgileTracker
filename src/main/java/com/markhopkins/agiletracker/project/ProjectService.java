package com.markhopkins.agiletracker.project;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.markhopkins.agiletracker.project.dto.ProjectRequest;
import com.markhopkins.agiletracker.project.dto.ProjectResponse;
import com.markhopkins.agiletracker.project.exception.ProjectHasActiveSprintsException;
import com.markhopkins.agiletracker.project.exception.ProjectNotFoundException;
import com.markhopkins.agiletracker.sprint.SprintRepository;
import com.markhopkins.agiletracker.user.UserRepository;
import com.markhopkins.agiletracker.user.exception.UserNotFoundException;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class ProjectService {
        private final ProjectRepository projectRepository;
        private final UserRepository userRepository;
        private final ProjectMapper projectMapper;
        private final SprintRepository sprintRepository;

        public List<ProjectResponse> findProjectsByOwnerId(Long id) {
                if (!userRepository.existsByIdAndIsDeletedFalse(id)) {
                        throw new UserNotFoundException(id);
                }
                return projectRepository.findAllByOwnerId(id).stream().map(projectMapper::toProjectResponse).toList();
        }

        public List<ProjectResponse> findProjectsByKeyword(String keyword) {
                if (keyword == null || keyword.isBlank()) {
                        return projectRepository.findAllActive().stream().map(projectMapper::toProjectResponse)
                                        .toList();
                }
                return projectRepository.findProjectsByKeyword(keyword).stream().map(projectMapper::toProjectResponse)
                                .toList();
        }

        public ProjectResponse getProjectById(Long id) {
                return projectMapper.toProjectResponse(projectRepository.findProjectById(id)
                                .orElseThrow(() -> new ProjectNotFoundException(id)));
        }

        public ProjectResponse createProject(ProjectRequest request) {
                var owner = (userRepository.findUserById(request.getOwnerId()))
                                .orElseThrow(() -> new UserNotFoundException(request.getOwnerId()));

                return projectMapper.toProjectResponse(
                                projectRepository.save(
                                                Project.builder()
                                                                .name(request.getName())
                                                                .description(request.getDescription())
                                                                .owner(owner)
                                                                .createdAt(LocalDateTime.now())
                                                                .updatedAt(LocalDateTime.now())
                                                                .build()));
        }

        public void deleteProject(Long id) {
                var project = projectRepository.findProjectById(id)
                                .orElseThrow(() -> new ProjectNotFoundException(id));
                if (sprintRepository.existsByProjectIdAndIsDeletedFalse(id)) {
                        throw new ProjectHasActiveSprintsException(id);
                }
                project.setIsDeleted(true);
                project.setDeletedAt(LocalDateTime.now());
                projectRepository.save(project);
        }

        public ProjectResponse updateProject(Long id, ProjectRequest request) {
                var project = projectRepository.findProjectById(id)
                                .orElseThrow(() -> new ProjectNotFoundException(id));
                if (request.getName() != null && !request.getName().isBlank()) {
                        project.setName(request.getName());
                }
                if (request.getDescription() != null && !request.getDescription().isBlank()) {
                        project.setDescription(request.getDescription());
                }
                if (request.getOwnerId() != null) {
                        project.setOwner(userRepository.findUserById(request.getOwnerId())
                                        .orElseThrow(() -> new UserNotFoundException(request.getOwnerId())));
                }
                project.setUpdatedAt(LocalDateTime.now());
                return projectMapper.toProjectResponse(projectRepository.save(project));
        }
}
