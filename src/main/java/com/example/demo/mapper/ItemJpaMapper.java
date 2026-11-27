package com.example.demo.mapper;

import com.example.demo.jpa.ItemJpa;
import com.example.demo.model.Item;
import org.springframework.stereotype.Component;

@Component
public class ItemJpaMapper {
    public ItemJpa toPersistence(Item item) {
        return new ItemJpa(item.getId(), item.getTitle(), item.getDescription(), item.isDone());
    }

    public Item fromPersistence(ItemJpa storedItem) {
        return new Item(storedItem.getId(), storedItem.getTitle(), storedItem.getDescription(), storedItem.isDone());
    }
}
