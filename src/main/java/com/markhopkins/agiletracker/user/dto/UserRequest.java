package com.markhopkins.agiletracker.user.dto;
import com.markhopkins.agiletracker.validation.OnCreate;
import com.markhopkins.agiletracker.validation.OnUpdate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequest {
    @NotBlank(groups = OnCreate.class, message = "Email is required")
    @Email(groups = {OnCreate.class, OnUpdate.class}, message = "Email must be a valid email address")
    @Size(groups = {OnCreate.class, OnUpdate.class}, max = 100, message = "Email must not exceed 100 characters")
    private String email;

    @NotBlank(groups = OnCreate.class, message = "Password is required")
    @Size(groups = OnCreate.class, min = 8, max = 50, message = "Password must be between 8 and 255 characters")
    @Pattern(groups = OnCreate.class, regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).*$", message = "Password must contain at least one uppercase letter, one lowercase letter, and one number")
    private String password;

    @NotBlank(groups = OnCreate.class, message = "Name is required")
    @Size(groups = {OnCreate.class, OnUpdate.class}, min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;
}