package com.example.demo.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "app_user")
public class UserJpa {
    @Id
    private UUID id;
    private String name;

    @OneToMany(mappedBy = "user")
    private Set<ItemJpa> items = new HashSet<>();

    public UserJpa() {
    }

    public UserJpa(UUID id, String name) {
        this.id = id == null ? UUID.randomUUID() : id;
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
