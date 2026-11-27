package com.example.demo.repository;

import com.example.demo.jpa.ItemJpa;
import com.example.demo.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;
import java.util.List;

public interface ItemRepository extends JpaRepository<ItemJpa, UUID> {
    List<ItemJpa> findByUserId(UUID userId);

    List<ItemJpa> findByTagsId(UUID tagId);
}
