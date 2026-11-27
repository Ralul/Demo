package com.example.demo.persistence;

import com.example.demo.mapper.TagJpaMapper;
import com.example.demo.model.Tag;
import com.example.demo.repository.ItemRepository;
import com.example.demo.repository.TagRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Component
@Transactional
public class TagPersistence {
    private final TagRepository repository;
    private final ItemRepository itemRepository;
    private final TagJpaMapper mapper;

    public TagPersistence(TagRepository repository, ItemRepository itemRepository, TagJpaMapper mapper) {
        this.repository = repository;
        this.itemRepository = itemRepository;
        this.mapper = mapper;
    }

    public List<Tag> getAll() {
        return repository.findAll().stream().map(mapper::fromPersistence).toList();
    }

    public Tag getById(UUID id) {
        return mapper.fromPersistence(repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tag not found: " + id)));
    }

    public Tag create(Tag tag) {
        return mapper.fromPersistence(repository.save(mapper.toPersistence(tag)));
    }

    public Tag update(Tag tag) {
        var stored = repository.findById(tag.id())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tag not found: " + tag.id()));
        stored.setTitle(tag.title());
        return mapper.fromPersistence(repository.save(stored));
    }

    public void delete(UUID id) {
        var tag = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tag not found: " + id));
        itemRepository.deleteAll(itemRepository.findByTagsId(id));
        itemRepository.flush();
        repository.delete(tag);
    }
}
