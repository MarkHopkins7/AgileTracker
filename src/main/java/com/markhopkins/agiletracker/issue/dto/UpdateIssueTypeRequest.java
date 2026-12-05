package com.markhopkins.agiletracker.issue.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateIssueTypeRequest {
    @NotBlank(message =  "Type is required")
    private String type;
}
