package com.markhopkins.agiletracker.sprint;

import org.mapstruct.Mapper;

import com.markhopkins.agiletracker.sprint.dto.SprintResponse;

@Mapper(componentModel = "spring")
public interface SprintMapper {
    SprintResponse toSprintResponse(Sprint sprint);
}
