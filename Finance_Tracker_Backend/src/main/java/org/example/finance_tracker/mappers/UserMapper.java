package org.example.finance_tracker.mappers;

import org.example.finance_tracker.dtos.RegisterUserRequest;
import org.example.finance_tracker.dtos.UserDto;
import org.example.finance_tracker.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(RegisterUserRequest request);
}
