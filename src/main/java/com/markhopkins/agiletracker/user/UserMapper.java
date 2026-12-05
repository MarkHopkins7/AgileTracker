package com.markhopkins.agiletracker.user;

import java.util.List;

import org.mapstruct.Mapper;

import com.markhopkins.agiletracker.user.dto.UserOptionResponse;
import com.markhopkins.agiletracker.user.dto.UserResponse;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toUserResponse(User user);
    List<UserResponse> toUserResponseList(List<User> users);
    UserOptionResponse toUserOptionResponse(User user);
}
