package com.example.demo.service;

import com.example.demo.model.Item;
import com.example.demo.persistence.ItemPersistence;
import com.example.demo.repository.ItemRepository;
import org.springframework.stereotype.Service;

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

    public Item getById(UUID id) {
        return persistence.getById(id);
    }

    public Item Create(Item item) {
        return persistence.Create(item);
    }

    public Item Update(Item item) {
        return persistence.Update(item);
    }

    public void Delete(UUID id) {
        persistence.Delete(id);
    }
}
