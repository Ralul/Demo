package com.example.demo.service;

import com.example.demo.model.Tag;
import com.example.demo.persistence.TagPersistence;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TagService {
    private final TagPersistence persistence;

    public TagService(TagPersistence persistence) {
        this.persistence = persistence;
    }

    public List<Tag> getAll() { return persistence.getAll(); }
    public Tag getById(UUID id) { return persistence.getById(id); }
    public Tag create(Tag tag) { return persistence.create(tag); }
    public Tag update(Tag tag) { return persistence.update(tag); }
    public void delete(UUID id) { persistence.delete(id); }
}
