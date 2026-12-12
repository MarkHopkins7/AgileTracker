package com.markhopkins.agiletracker.comment;

import org.springframework.web.bind.annotation.RestController;

import com.markhopkins.agiletracker.comment.dto.CommentResponse;

import lombok.AllArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController 
@AllArgsConstructor 
@RequestMapping("/api/comments")
public class CommentController {
    private final CommentService commentService;

    @GetMapping("/{id}")
    public ResponseEntity<CommentResponse> getCommentById(@PathVariable Long id) {
        return ResponseEntity.ok(commentService.getCommentById(id));
    }

    @GetMapping("/issue/{id}")
    public ResponseEntity<List<CommentResponse>> getCommentsByIssueId(@PathVariable("id") Long issueId) {
        return ResponseEntity.ok(commentService.getCommentsByIssueId(issueId));
    }
    
}
