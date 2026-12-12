package com.markhopkins.agiletracker.comment.dto;

import java.time.LocalDateTime;
import com.markhopkins.agiletracker.user.dto.UserResponse;

import lombok.Data;

@Data 
public class CommentResponse {
    private Long id;
    private Long issueId;
    private UserResponse author;
    private String message;
    private Boolean isDeleted;
    private LocalDateTime deletedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
