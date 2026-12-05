package com.markhopkins.agiletracker.issue.dto;

import com.markhopkins.agiletracker.issue.IssuePriority;
import com.markhopkins.agiletracker.issue.IssueStatus;
import com.markhopkins.agiletracker.issue.IssueType;
import com.markhopkins.agiletracker.project.dto.ProjectResponse;
import com.markhopkins.agiletracker.sprint.dto.SprintResponse;
import com.markhopkins.agiletracker.user.dto.UserResponse;

import lombok.Data;

@Data
public class IssueResponse {
    private Long id;
    private String title;
    private String description;
    private IssueStatus issueStatus;
    private IssuePriority issuePriority;
    private IssueType issueType;
    private ProjectResponse project;
    private UserResponse reporter;
    private UserResponse owner;
    private UserResponse assignee;
    private SprintResponse sprint;
    private Boolean isDeleted;
}
