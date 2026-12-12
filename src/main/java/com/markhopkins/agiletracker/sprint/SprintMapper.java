package com.markhopkins.agiletracker.sprint;

import org.mapstruct.Mapper;

import com.markhopkins.agiletracker.sprint.dto.SprintResponse;
import com.markhopkins.agiletracker.project.ProjectMapper;

@Mapper(componentModel = "spring", uses = ProjectMapper.class)
public interface SprintMapper {
    SprintResponse toSprintResponse(Sprint sprint);
}
