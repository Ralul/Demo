package com.example.demo.jpa;

import com.example.demo.model.Audit;
import jakarta.persistence.*;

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

    @Embedded
    private AuditJpa audit;

    public TagJpa() {
    }

    public TagJpa(UUID id, String title, Audit audit) {
        this.id = id == null ? UUID.randomUUID() : id;
        this.title = title;
        this.audit = new AuditJpa(audit);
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

    public Set<ItemJpa> getItems() {
        return items;
    }

    public void setItems(Set<ItemJpa> items) {
        this.items = items;
    }

    public AuditJpa getAudit() {
        return audit;
    }

    public void setAudit(AuditJpa audit) {
        this.audit = audit;
    }
}
