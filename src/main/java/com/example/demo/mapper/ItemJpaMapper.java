package com.example.demo.mapper;

import com.example.demo.jpa.ItemJpa;
import com.example.demo.jpa.TagJpa;
import com.example.demo.model.Item;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class ItemJpaMapper {
    private final AuditJpaMapper auditJpaMapper = new AuditJpaMapper();

    public ItemJpa toPersistence(Item item) {
        return new ItemJpa(item.getId(), item.getTitle(), item.getDescription(), item.isDone(), item.getAudit());
    }

    public Item fromPersistence(ItemJpa storedItem) {
        var item = new Item(storedItem.getId(), storedItem.getTitle(), storedItem.getDescription(), storedItem.isDone(), auditJpaMapper.fromPersistence(storedItem.getAudit()));
        if (storedItem.getUser() != null) {
            item.setUserId(storedItem.getUser().getId());
        }

        if (storedItem.getTags() != null) {
            item.setTagIds(storedItem.getTags().stream().map(TagJpa::getId).collect(Collectors.toSet()));
        }

        return item;
    }
}
