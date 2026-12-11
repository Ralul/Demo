package com.example.demo.jpa;

import com.example.demo.model.Audit;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "app_user")
public class UserJpa {
    @Id
    private UUID id;
    private String name;

    @Embedded
    private AuditJpa audit;

    @OneToMany(mappedBy = "user")
    private Set<ItemJpa> items = new HashSet<>();

    public UserJpa() {
    }

    public UserJpa(UUID id, String name, Audit audit) {
        this.id = id == null ? UUID.randomUUID() : id;
        this.name = name;
        this.audit = new AuditJpa(audit);
    }

    public UserJpa(UUID id, String name) {
        this(id, name, new Audit());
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

    public void setId(UUID id) {
        this.id = id;
    }

    public AuditJpa getAudit() {
        return audit;
    }

    public void setAudit(AuditJpa audit) {
        this.audit = audit;
    }

    public Set<ItemJpa> getItems() {
        return items;
    }

    public void setItems(Set<ItemJpa> items) {
        this.items = items;
    }
}
