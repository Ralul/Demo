package com.example.demo.dto;

import java.util.Set;
import java.util.UUID;

public class ItemRequestDto {
    private String title;
    private String description;
    private boolean isDone;
    private UUID userId;
    private Set<UUID> tagIds;
    private boolean userIdProvided;
    private boolean tagIdsProvided;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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
}
