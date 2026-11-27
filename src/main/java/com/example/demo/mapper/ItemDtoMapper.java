package com.example.demo.mapper;

import com.example.demo.dto.ItemDto;
import com.example.demo.dto.ItemRequestDto;
import com.example.demo.model.Item;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ItemDtoMapper {
    public ItemDto toDto(Item item) {
        var dto = new ItemDto();
        dto.setId(item.getId());
        dto.setTitle(item.getTitle());
        dto.setDescription(item.getDescription());
        dto.setDone(item.isDone());
        dto.setUserId(item.getUserId());
        dto.setTagIds(item.getTagIds());
        return dto;
    }

    public Item fromDto(ItemDto dto) {
        var item = new Item();
        item.setId(dto.getId());
        item.setTitle(dto.getTitle());
        item.setDescription(dto.getDescription());
        item.setDone(dto.isDone());
        item.setUserId(dto.getUserId());
        item.setTagIds(dto.getTagIds());
        return item;
    }

    public Item fromRequestDto(ItemRequestDto dto, UUID id) {
        var item = new Item();
        item.setId(id);
        item.setTitle(dto.getTitle());
        item.setDescription(dto.getDescription());
        item.setDone(dto.isDone());
        if (dto.hasUserId()) {
            item.setUserId(dto.getUserId());
        }
        if (dto.hasTagIds()) {
            item.setTagIds(dto.getTagIds());
        }
        return item;
    }

    public Item fromRequestDto(ItemRequestDto dto) {
        return fromRequestDto(dto, null);
    }
}
