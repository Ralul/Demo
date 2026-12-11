package com.example.demo.mapper;

import com.example.demo.dto.TagDto;
import com.example.demo.dto.TagRequestDto;
import com.example.demo.model.Tag;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class TagDtoMapper {
    public TagDto toDto(Tag tag) {
        return new TagDto(tag.getId(), tag.getTitle(), tag.getAudit());
    }

    public Tag fromRequestDto(TagRequestDto request, UUID id) {
        Tag tag = new Tag();
        tag.setId(id);
        tag.setTitle(request.title());
        return tag;
    }
}
