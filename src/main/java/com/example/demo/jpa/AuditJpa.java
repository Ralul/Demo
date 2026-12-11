package com.example.demo.jpa;

import com.example.demo.model.Audit;
import jakarta.persistence.Embeddable;

import java.time.LocalDateTime;

@Embeddable
public class AuditJpa {
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public AuditJpa(Audit audit){
        this.createdAt = audit.getCreatedAt();
        this.updatedAt = audit.getUpdatedAt();
    }

    public AuditJpa() {
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
