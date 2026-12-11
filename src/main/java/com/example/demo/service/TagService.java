package com.example.demo.service;

import com.example.demo.model.Audit;
import com.example.demo.model.Tag;
import com.example.demo.persistence.TagPersistence;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class TagService {
    private final TagPersistence persistence;

    public TagService(TagPersistence persistence) {
        this.persistence = persistence;
    }

    public List<Tag> getAll() {
        return persistence.getAll();
    }

    public Tag getById(UUID id) {
        return persistence.getById(id);
    }

    public Tag create(Tag tag) {
        tag.setAudit(new Audit());
        return persistence.create(tag);
    }

    public Tag update(Tag tag) {
        var existing = persistence.getById(tag.getId());
        appliesChanges(existing, tag);
        return persistence.update(existing);
    }

    public void delete(UUID id) {
        persistence.delete(id);
    }

    private void appliesChanges(Tag existing, Tag updated) {
        existing.setTitle(updated.getTitle());
        existing.getAudit().setUpdatedAt(LocalDateTime.now());
    }
}
