package com.example.demo.model;

import java.util.UUID;

public record User(UUID id, String name, Audit audit) {
    public User(UUID id, String name) {
        this(id, name, new Audit());
    }
}
