package com.markhopkins.agiletracker.comment;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.markhopkins.agiletracker.comment.dto.CommentResponse;
import com.markhopkins.agiletracker.user.UserMapper;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface CommentMapper {

    @Mapping(source="issue.id", target="issueId")
    CommentResponse toCommentResponse(Comment comment);
}
