package com.example.demo.model;

import java.util.UUID;

public class Tag {
    private UUID id;
    private String title;
    private Audit audit;

    public Tag() {}

    public Tag(UUID id, String title, Audit audit) {
        this.id = id;
        this.title = title;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public Audit getAudit() {
        return audit;
    }

    public void setAudit(Audit audit) {
        this.audit = audit;
    }
}
