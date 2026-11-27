package com.example.demo.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "tag")
public class TagJpa {
    @Id
    private UUID id;
    private String title;

    @ManyToMany(mappedBy = "tags")
    private Set<ItemJpa> items = new HashSet<>();

    public TagJpa() {
    }

    public TagJpa(UUID id, String title) {
        this.id = id == null ? UUID.randomUUID() : id;
        this.title = title;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
