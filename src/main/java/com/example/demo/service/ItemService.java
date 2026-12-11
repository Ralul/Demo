package com.example.demo.service;

import com.example.demo.model.Audit;
import com.example.demo.model.Item;
import com.example.demo.persistence.ItemPersistence;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

@Service
public class ItemService {
    private final ItemPersistence persistence;

    public ItemService(ItemPersistence itemPersistence) {
        this.persistence = itemPersistence;
    }

    public ArrayList<Item> getAll() {
        return persistence.getAll();
    }

    public ArrayList<Item> getAllWithTagSearchTerm(String tagSearchTerm) {
        var result = persistence.getAllWithTagSearchTerm(tagSearchTerm);
        return result;
    }
    public Item getById(UUID id) {
        return persistence.getById(id);
    }

    public Item Create(Item item) {
        item.setAudit(new Audit());
        return persistence.Create(item);
    }

    public Item Update(Item item) {
        var existing = persistence.getById(item.getId());
        appliesChanges(existing, item);
        return persistence.Update(existing);
    }

    public void Delete(UUID id) {
        persistence.Delete(id);
    }

    private void appliesChanges(Item existing, Item updated) {
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setDone(updated.isDone());
        existing.setTagIds(updated.getTagIds());
        existing.setUserId(updated.getUserId());
        existing.getAudit().setUpdatedAt(LocalDateTime.now());
    }
}
