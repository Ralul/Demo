package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.persistence.UserPersistence;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private final UserPersistence persistence;

    public UserService(UserPersistence persistence) {
        this.persistence = persistence;
    }

    public List<User> getAll() { return persistence.getAll(); }
    public User getById(UUID id) { return persistence.getById(id); }
    public User create(User user) { return persistence.create(user); }
    public User update(User user) { return persistence.update(user); }
    public void delete(UUID id) { persistence.delete(id); }
}
