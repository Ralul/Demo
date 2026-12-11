package com.example.demo.persistence;

import com.example.demo.mapper.UserJpaMapper;
import com.example.demo.model.User;
import com.example.demo.repository.ItemRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Component
@Transactional
public class UserPersistence {
    private final UserRepository repository;
    private final ItemRepository itemRepository;
    private final UserJpaMapper mapper;

    public UserPersistence(UserRepository repository, ItemRepository itemRepository, UserJpaMapper mapper) {
        this.repository = repository;
        this.itemRepository = itemRepository;
        this.mapper = mapper;
    }

    public List<User> getAll() {
        return repository.findAll().stream().map(mapper::fromPersistence).toList();
    }

    public User getById(UUID id) {
        return mapper.fromPersistence(repository.findById(id)
                .orElseThrow());
    }

    public User create(User user) {
        return mapper.fromPersistence(repository.save(mapper.toPersistence(user)));
    }

    public User update(User user) {
        var stored = repository.findById(user.id())
                .orElseThrow();
        stored.setName(user.name());
        stored.setAudit(mapper.toPersistence(user).getAudit());
        return mapper.fromPersistence(repository.save(stored));
    }

    public void delete(UUID id) {
        var user = repository.findById(id)
                .orElseThrow();
        itemRepository.deleteAll(itemRepository.findByUserId(id));
        itemRepository.flush();
        repository.delete(user);
    }
}
