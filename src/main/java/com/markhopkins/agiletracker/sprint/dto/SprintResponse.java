package com.markhopkins.agiletracker.sprint.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.markhopkins.agiletracker.project.dto.ProjectResponse;
import com.markhopkins.agiletracker.sprint.SprintStatus;

import lombok.Data;

@Data
public class SprintResponse {
    private Long id;
    private ProjectResponse project;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private SprintStatus status;
    private LocalDateTime createdAt;
}
