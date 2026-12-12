package com.markhopkins.agiletracker.sprint;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.markhopkins.agiletracker.exception.InvalidEnumValueException;
import com.markhopkins.agiletracker.exception.InvalidRequestException;
import com.markhopkins.agiletracker.project.ProjectRepository;
import com.markhopkins.agiletracker.project.exception.ProjectNotFoundException;
import com.markhopkins.agiletracker.sprint.dto.SprintRequest;
import com.markhopkins.agiletracker.sprint.dto.SprintResponse;
import com.markhopkins.agiletracker.sprint.exception.SprintNotFoundException;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class SprintService {
    private final SprintRepository sprintRepository;
    private final SprintMapper sprintMapper;
    private final ProjectRepository projectRepository;

    public List<SprintResponse> findSprintsByKeyword(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return sprintRepository.findAllActive().stream().map(sprintMapper::toSprintResponse).toList();
        }
        return sprintRepository.findSprintsByKeyword(keyword).stream().map(sprintMapper::toSprintResponse).toList();
    }

    public void deleteSprint(Long id) {
        var sprint = sprintRepository.findById(id)
                .orElseThrow(() -> new SprintNotFoundException(id));
        // check for any issues if exists then cannot delete
        sprint.setIsDeleted(true);
        sprint.setDeletedAt(LocalDateTime.now());
        sprintRepository.save(sprint);
    }

    public SprintResponse getSprintById(Long id) {
        return sprintMapper.toSprintResponse(sprintRepository.findSprintById(id)
                .orElseThrow(() -> new SprintNotFoundException(id)));
    }

    public SprintResponse createSprint(SprintRequest request) {
        if (request.getStartDate() != null && request.getEndDate() != null &&
                request.getStartDate().isAfter(request.getEndDate())) {
            throw new InvalidRequestException("Start date must be before end date");
        }
        SprintStatus status;
        try {
            status = SprintStatus.valueOf(request.getStatus().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidEnumValueException(
                    "Invalid status. Valid statuses are: " + Arrays.toString(SprintStatus.values()));
        }
        var sprint = Sprint.builder()
                .project(projectRepository.findProjectById(request.getProjectId())
                        .orElseThrow(() -> new ProjectNotFoundException(request.getProjectId())))
                .name(request.getName())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .status(status)
                .createdAt(LocalDateTime.now())
                .build();
        return sprintMapper.toSprintResponse(sprintRepository.save(sprint));
    }

    public SprintResponse updateSprint(Long id, SprintRequest request) {
        if (request.getStartDate() != null && request.getEndDate() != null &&
                request.getStartDate().isAfter(request.getEndDate())) {
            throw new InvalidRequestException("Start date must be before end date");
        }
        var sprint = sprintRepository.findSprintById(id)
                .orElseThrow(() -> new SprintNotFoundException(id));
        if (request.getProjectId() != null) {
            var project = projectRepository.findProjectById(request.getProjectId())
                    .orElseThrow(() -> new ProjectNotFoundException(request.getProjectId()));
            sprint.setProject(project);
        }
        if (request.getName() != null && !request.getName().isBlank()) {
            sprint.setName(request.getName());
        }
        if (request.getStatus() != null && !request.getStatus().isBlank()) {
            try {
                SprintStatus status = SprintStatus.valueOf(request.getStatus().toUpperCase());
                sprint.setStatus(status);
            } catch (IllegalArgumentException e) {
                throw new InvalidEnumValueException(
                        "Invalid status. Valid statuses are: " + Arrays.toString(SprintStatus.values()));
            }
        }
        if (request.getStartDate() != null) {
            sprint.setStartDate(request.getStartDate());
        }
        if (request.getEndDate() != null) {
            sprint.setEndDate(request.getEndDate());
        }

        sprintRepository.save(sprint);
        return sprintMapper.toSprintResponse(sprint);
    }
}
