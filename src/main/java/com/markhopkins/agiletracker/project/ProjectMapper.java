package com.markhopkins.agiletracker.project;

import java.util.List;

import org.mapstruct.Mapper;

import com.markhopkins.agiletracker.project.dto.ProjectResponse;
import com.markhopkins.agiletracker.user.UserMapper;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface ProjectMapper {
    ProjectResponse toProjectResponse(Project project);
    List<ProjectResponse> toProjectResponseList(List<Project> projects);
}
