package com.mini.project.mapper;

import com.mini.project.dto.UserDto;
import com.mini.project.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "roles", expression = "java(user.getRoles().stream().map(Role::getName).collect(Collectors.toSet()))")
    UserDto toDto(User user);
}

