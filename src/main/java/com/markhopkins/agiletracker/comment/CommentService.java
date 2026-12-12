package com.markhopkins.agiletracker.comment;

import org.springframework.stereotype.Service;

import com.markhopkins.agiletracker.comment.dto.CommentResponse;
import com.markhopkins.agiletracker.comment.exception.CommentNotFoundException;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class CommentService {
    private final CommentRepository commentRepository;
    private final CommentMapper commentMapper;

    public CommentResponse findCommentById(Long id){
        return commentMapper.toCommentResponse(commentRepository.findCommentById(id)
        .orElseThrow(() -> new CommentNotFoundException(id)));
    }
}
