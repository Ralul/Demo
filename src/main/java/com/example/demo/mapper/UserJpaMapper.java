package com.example.demo.mapper;

import com.example.demo.jpa.UserJpa;
import com.example.demo.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserJpaMapper {
    public UserJpa toPersistence(User user) {
        return new UserJpa(user.id(), user.name());
    }

    public User fromPersistence(UserJpa user) {
        return new User(user.getId(), user.getName());
    }
}
