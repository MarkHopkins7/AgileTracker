package com.markhopkins.agiletracker.project.dto;

import java.time.LocalDateTime;

import com.markhopkins.agiletracker.user.dto.UserResponse;

import lombok.Data;

@Data
public class ProjectResponse {
    private Long id;
    private String name;
    private String description;
    private UserResponse owner;
    private LocalDateTime createdAt;
}
