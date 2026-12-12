package com.markhopkins.agiletracker.issue;

import org.mapstruct.Mapper;

import com.markhopkins.agiletracker.issue.dto.IssueResponse;
import com.markhopkins.agiletracker.project.ProjectMapper;
import com.markhopkins.agiletracker.sprint.SprintMapper;
import com.markhopkins.agiletracker.user.UserMapper;

@Mapper(componentModel = "spring", uses = {ProjectMapper.class, UserMapper.class, SprintMapper.class})
public interface IssueMapper {
    IssueResponse toIssueResponse(Issue issue);
}
