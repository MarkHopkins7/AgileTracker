package com.markhopkins.agiletracker.project.dto;

import com.markhopkins.agiletracker.validation.OnCreate;
import com.markhopkins.agiletracker.validation.OnUpdate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProjectRequest {

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "Name is required")
    @Size(groups = {OnCreate.class, OnUpdate.class}, min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotNull(groups = {OnCreate.class, OnUpdate.class}, message = "Description must be provided")
    @Size(groups = {OnCreate.class, OnUpdate.class}, max = 5000, message = "Description must be below 5000 characters")
    private String description;

    @NotNull(groups = {OnCreate.class}, message = "OwnerId cannot be null")
    @Positive(groups = {OnCreate.class}, message = "OwnerId must be a positive number")
    private Long ownerId;
}
