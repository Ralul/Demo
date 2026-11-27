package com.example.demo.persistence;

import com.example.demo.mapper.ItemJpaMapper;
import com.example.demo.jpa.ItemJpa;
import com.example.demo.model.Item;
import com.example.demo.repository.ItemRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class ItemPersistence {
    private final ItemRepository repository;
    private final ItemJpaMapper mapper;

    public ItemPersistence(ItemRepository itemRepository, ItemJpaMapper itemJpaMapper) {
        repository = itemRepository;
        mapper = itemJpaMapper;
    }

    public ArrayList<Item> getAll() {
        var storedItems = repository.findAll();
        return (ArrayList<Item>) storedItems.stream().map(mapper::fromPersistence).collect(Collectors.toList());
    }

    public Item getById(UUID id) {
        var storedItem = repository.findById(id);
        ItemJpa item = storedItem.orElseThrow();
        return mapper.fromPersistence(item);
    }

    public Item Create(Item item) {
        var createdItem = repository.save(mapper.toPersistence(item));
        return mapper.fromPersistence(createdItem);
    }

    public Item Update(Item item) {
        var existingLocation = repository.findById(item.getId()).orElseThrow();

        existingLocation.setTitle(item.getTitle());
        existingLocation.setDescription(item.getDescription());
        existingLocation.setDone(item.isDone());

        return mapper.fromPersistence(repository.save(existingLocation));
    }

    public void Delete(UUID id) {
        repository.deleteById(id);
    }
}
