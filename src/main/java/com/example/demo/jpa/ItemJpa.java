package com.example.demo.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "item")
public class ItemJpa {

    @Id
    private UUID id;
    private String title;
    private String description;
    private boolean isDone;

    public ItemJpa() {
    }

    public ItemJpa(UUID id, String name, String description, boolean idDone) {
        this.id = Objects.requireNonNullElseGet(id, UUID::randomUUID);
        this.title = name;
        this.description = description;
        this.isDone = idDone;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String name) {
        this.title = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setDone(boolean done) {
        isDone = done;
    }
}
