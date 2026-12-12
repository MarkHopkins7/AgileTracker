package com.markhopkins.agiletracker.comment;

import java.util.List;

import org.springframework.stereotype.Service;

import com.markhopkins.agiletracker.comment.dto.CommentResponse;
import com.markhopkins.agiletracker.comment.exception.CommentNotFoundException;
import com.markhopkins.agiletracker.issue.IssueRepository;
import com.markhopkins.agiletracker.issue.exception.IssueNotFoundException;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class CommentService {
    private final CommentRepository commentRepository;
    private final IssueRepository issueRepository;
    private final CommentMapper commentMapper;

    public CommentResponse getCommentById(Long id){
        return commentMapper.toCommentResponse(commentRepository.findCommentById(id)
        .orElseThrow(() -> new CommentNotFoundException(id)));
    }

    public List<CommentResponse> getCommentsByIssueId(Long issueId){
        if (!issueRepository.existsByIdAndIsDeletedFalse(issueId)) {
            throw new IssueNotFoundException(issueId);
        }
        return commentRepository.findCommentsByIssueId(issueId).stream().map(commentMapper::toCommentResponse).toList();
    }
}
