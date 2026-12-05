package com.markhopkins.agiletracker.issue.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateIssueRequest {
    @NotBlank(message = "Title must be provided")
    @Size(min = 2, max = 200, message = "Title must be between 2 and 200 characters")
    private String title;

    @Size(max = 5000, message = "Description cannot be more than 5000 characters")
    private String description;

    @NotBlank(message = "Status must be provided")
    private String status;

    @NotBlank(message = "Priority must be provided")
    private String priority;

    @NotBlank(message = "Type must be provided")
    private String type;

    @NotNull(message = "Project id must be provided")
    @Positive(message = "Project id must be a positive number")
    private Long projectId;

    @NotNull(message = "Reporter id must be provided")
    @Positive(message = "Reporter id must be a positive number")
    private Long reporterId;

    @Positive(message = "Owner id must be a positive number")
    private Long ownerId;

    @Positive(message = "Assignee id must be a positive number")
    private Long assigneeId;

    @Positive(message = "Sprint id must be a positive number")
    private Long sprintId;
}