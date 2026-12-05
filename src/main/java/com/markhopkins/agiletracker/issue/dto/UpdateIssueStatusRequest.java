package com.markhopkins.agiletracker.issue.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateIssueStatusRequest {
    @NotBlank(message = "Status is required")
    private String status;
}