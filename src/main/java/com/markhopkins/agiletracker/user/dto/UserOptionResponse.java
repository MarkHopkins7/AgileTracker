package com.markhopkins.agiletracker.user.dto;

import com.markhopkins.agiletracker.user.UserRole;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserOptionResponse {
    private Long id;
    private String name;
    private String email;
    private UserRole role;
}
