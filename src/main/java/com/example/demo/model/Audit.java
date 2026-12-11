package com.example.demo.model;

import com.example.demo.jpa.AuditJpa;

import java.time.LocalDateTime;

public class Audit {
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Audit(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
    }
    public Audit(AuditJpa auditJpa){
        this.createdAt = auditJpa.getCreatedAt();
        this.updatedAt = auditJpa.getUpdatedAt();
    }

    public Audit(LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
