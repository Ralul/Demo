package com.example.demo.mapper;

import com.example.demo.dto.UserDto;
import com.example.demo.dto.UserRequestDto;
import com.example.demo.model.User;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UserDtoMapper {
    public UserDto toDto(User user) {
        return new UserDto(user.id(), user.name(), user.audit());
    }

    public User fromRequestDto(UserRequestDto request, UUID id) {
        return new User(id, request.name());
    }
}
