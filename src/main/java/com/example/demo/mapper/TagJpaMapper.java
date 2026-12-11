package com.example.demo.mapper;

import com.example.demo.jpa.TagJpa;
import com.example.demo.model.Tag;
import org.springframework.stereotype.Component;

@Component
public class TagJpaMapper {
    private final AuditJpaMapper auditJpaMapper = new AuditJpaMapper();
    public TagJpa toPersistence(Tag tag) {
        return new TagJpa(tag.getId(), tag.getTitle(), tag.getAudit());
    }

    public Tag fromPersistence(TagJpa storedTag) {
        Tag model = new Tag();
        model.setId(storedTag.getId());
        model.setTitle(storedTag.getTitle());
        model.setAudit(auditJpaMapper.fromPersistence(storedTag.getAudit()));
        return model;
    }
}
