package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.model.Audit;
import com.example.demo.persistence.UserPersistence;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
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
    public User create(User user) {
        user = new User(user.id(), user.name(), new Audit());
        return persistence.create(user);
    }

    public User update(User user) {
        var existing = persistence.getById(user.id());
        existing.audit().setUpdatedAt(LocalDateTime.now());
        return persistence.update(new User(existing.id(), user.name(), existing.audit()));
    }
    public void delete(UUID id) { persistence.delete(id); }
}
