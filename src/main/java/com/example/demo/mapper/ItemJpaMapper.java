package com.example.demo.mapper;

import com.example.demo.jpa.ItemJpa;
import com.example.demo.model.Item;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class ItemJpaMapper {
    public ItemJpa toPersistence(Item item) {
        return new ItemJpa(item.getId(), item.getTitle(), item.getDescription(), item.isDone());
    }

    public Item fromPersistence(ItemJpa storedItem) {
        var item = new Item(storedItem.getId(), storedItem.getTitle(), storedItem.getDescription(), storedItem.isDone());
        item.setUserId(storedItem.getUser() == null ? null : storedItem.getUser().getId());
        item.setTagIds(storedItem.getTags().stream().map(tag -> tag.getId()).collect(Collectors.toSet()));
        return item;
    }
}
