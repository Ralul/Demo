package com.example.demo.mapper;

import com.example.demo.dto.ItemDto;
import com.example.demo.dto.ItemRequestDto;
import com.example.demo.model.Item;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ItemDtoMapper {
    public ItemDto toDto(Item item) {
        return new ItemDto(item.getId(), item.getTitle(), item.getDescription(), item.isDone(), item.getUserId(), item.getTagIds(), item.getAudit());
    }

    public Item fromRequestDto(ItemRequestDto dto, UUID id) {
        var item = new Item();
        item.setId(id);
        item.setTitle(dto.title());
        item.setDescription(dto.description());
        item.setDone(dto.done());
        item.setUserId(dto.userId());
        item.setTagIds(dto.tagIds());
        return item;
    }

    public Item fromRequestDto(ItemRequestDto dto) {
        return fromRequestDto(dto, null);
    }
}
