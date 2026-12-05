package com.markhopkins.agiletracker.issue.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateIssuePriorityRequest {
     @NotBlank(message = "Priority is required")
    private String priority;
}
