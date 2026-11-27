package com.example.demo.mapper;

import com.example.demo.jpa.TagJpa;
import com.example.demo.model.Tag;
import org.springframework.stereotype.Component;

@Component
public class TagJpaMapper {
    public TagJpa toPersistence(Tag tag) {
        return new TagJpa(tag.id(), tag.title());
    }

    public Tag fromPersistence(TagJpa tag) {
        return new Tag(tag.getId(), tag.getTitle());
    }
}
