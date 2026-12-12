package com.markhopkins.agiletracker.comment;

import org.mapstruct.Mapper;

import com.markhopkins.agiletracker.comment.dto.CommentResponse;

@Mapper(componentModel = "spring")
public interface CommentMapper {
    CommentResponse toCommentResponse(Comment comment);
}
