package com.example.demo.model;

import jakarta.annotation.Nullable;

import java.util.UUID;
import java.util.Set;


public class Item {

    private UUID id;
    private String title;
    private String description;
    private boolean isDone;
    @Nullable
    private UUID userId;
    private Set<UUID> tagIds;
    private boolean userIdProvided;
    private boolean tagIdsProvided;
    private Audit audit;

    public Item() {
    }

    public Item(UUID id, String name, String description, boolean idDone, Audit audit) {
        this.id = id;
        this.title = name;
        this.description = description;
        this.isDone = idDone;
        this.audit = audit;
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

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
        this.userIdProvided = true;
    }

    public Set<UUID> getTagIds() {
        return tagIds;
    }

    public void setTagIds(Set<UUID> tagIds) {
        this.tagIds = tagIds;
        this.tagIdsProvided = true;
    }

    public boolean hasUserId() {
        return userIdProvided;
    }

    public boolean hasTagIds() {
        return tagIdsProvided;
    }

    public Audit getAudit() {
        return audit;
    }

    public void setAudit(Audit audit) {
        this.audit = audit;
    }
}
