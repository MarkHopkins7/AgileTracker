package com.markhopkins.agiletracker.comment.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data 
public class CommentResponse {
    private Long id;
    private Long issue_id;
    private Long author_id;
    private String message;
    private Boolean is_deleted;
    private LocalDateTime deleted_at;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
}
