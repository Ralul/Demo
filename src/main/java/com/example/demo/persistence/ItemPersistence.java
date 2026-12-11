package com.example.demo.persistence;

import com.example.demo.jpa.TagJpa;
import com.example.demo.mapper.ItemJpaMapper;
import com.example.demo.jpa.ItemJpa;
import com.example.demo.model.Item;
import com.example.demo.repository.ItemRepository;
import com.example.demo.repository.TagRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.orm.jpa.EntityManagerFactoryInfo;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Component
@Transactional
public class ItemPersistence {
    private final ItemRepository repository;
    private final ItemJpaMapper mapper;
    private final UserRepository userRepository;
    private final TagRepository tagRepository;

    public ItemPersistence(ItemRepository itemRepository, ItemJpaMapper itemJpaMapper,
                           UserRepository userRepository, TagRepository tagRepository) {
        repository = itemRepository;
        mapper = itemJpaMapper;
        this.userRepository = userRepository;
        this.tagRepository = tagRepository;
    }

    public ArrayList<Item> getAll() {
        var storedItems = repository.findAll();
        return (ArrayList<Item>) storedItems.stream().map(mapper::fromPersistence).collect(Collectors.toList());
    }

    public ArrayList<Item> getAllWithTagSearchTerm(String tagSearchTerm) {
        var storedItems = repository.findAllByTagSearchTerm(tagSearchTerm);
        return (ArrayList<Item>) storedItems.stream().map(mapper::fromPersistence).collect(Collectors.toList());
    }

    public Item getById(UUID id) {
        var storedItem = repository.findById(id);
        ItemJpa item = storedItem.orElseThrow();
        return mapper.fromPersistence(item);
    }

    public Item Create(Item item) {
        var entity = mapper.toPersistence(item);
        updateAssociations(entity, item);
        var createdItem = repository.save(entity);
        return mapper.fromPersistence(createdItem);
    }

    public Item Update(Item item) {
        var entity = mapper.toPersistence(item);
        updateAssociations(entity, item);
        return mapper.fromPersistence(repository.save(entity));
    }

    public void Delete(UUID id) {
        repository.deleteById(id);
    }

    private void updateAssociations(ItemJpa entity, Item item) {
        if (item.hasUserId()) {
            var user = item.getUserId() == null ? null : userRepository.findById(item.getUserId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown userId: " + item.getUserId()));
            entity.setUser(user);
        }
        if (item.hasTagIds()) {
            var ids = item.getTagIds();
            if (ids == null || ids.stream().anyMatch(Objects::isNull)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "tagIds must be an array of non-null UUIDs");
            }
            var tags = tagRepository.findAllById(ids);
            if (tags.size() != ids.size()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "One or more tagIds do not exist");
            }
            entity.setTags(new HashSet<>(tags));
        }
    }
}
