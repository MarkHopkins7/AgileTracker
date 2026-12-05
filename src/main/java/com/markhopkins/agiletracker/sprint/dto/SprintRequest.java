package com.markhopkins.agiletracker.sprint.dto;

import java.time.LocalDate;

import com.markhopkins.agiletracker.validation.OnCreate;
import com.markhopkins.agiletracker.validation.OnUpdate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SprintRequest {
    @NotNull(groups = OnCreate.class, message = "ProjectId cannot be null")
    @Positive(groups = {OnCreate.class, OnUpdate.class}, message = "OwnerId must be a positive number")
    private Long projectId;

    @NotBlank(groups = OnCreate.class, message = "Name is required")
    @Size(groups = {OnCreate.class, OnUpdate.class}, min = 2, max = 100, message = "Name must be between 2 to 100 characters")
    private String name;

    @NotBlank(groups = OnCreate.class, message = "Status is required")
    private String status;

    private LocalDate startDate;
    private LocalDate endDate;
}
