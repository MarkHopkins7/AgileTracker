package com.markhopkins.agiletracker.issue.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateIssueRequest {
    @Size(min = 2, max = 200, message = "Title must be between 2 and 200 characters")
    private String title;

    @Size(max = 5000, message = "Description cannot be more than 5000 characters")
    private String description;

    @Positive(message = "Project id must be a positive number")
    private Long projectId;

    @Positive(message = "Reporter id must be a positive number")
    private Long reporterId;

    @Min(value = -1, message = "Owner id must be -1 (unassign) or a positive number")
    private Long ownerId;

    @Min(value = -1, message = "Assignee id must be -1 (unassign) or a positive number")
    private Long assigneeId;

    @Min(value = -1, message = "Sprint id must be -1 (unassign) or a positive number")
    private Long sprintId;
}
