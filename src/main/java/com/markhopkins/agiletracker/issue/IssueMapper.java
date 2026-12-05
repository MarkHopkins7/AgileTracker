package com.markhopkins.agiletracker.issue;

import org.mapstruct.Mapper;

import com.markhopkins.agiletracker.issue.dto.IssueResponse;

@Mapper(componentModel = "spring")
public interface IssueMapper {
    IssueResponse toIssueResponse(Issue issue);
}
