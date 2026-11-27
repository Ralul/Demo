package com.example.demo.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "item")
public class ItemJpa {

    @Id
    private UUID id;
    private String title;
    private String description;
    private boolean isDone;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserJpa user;

    @ManyToMany
    @JoinTable(name = "item_tag",
            joinColumns = @JoinColumn(name = "item_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id"))
    private Set<TagJpa> tags = new HashSet<>();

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

    public UserJpa getUser() {
        return user;
    }

    public void setUser(UserJpa user) {
        this.user = user;
    }

    public Set<TagJpa> getTags() {
        return tags;
    }

    public void setTags(Set<TagJpa> tags) {
        this.tags = tags;
    }
}
