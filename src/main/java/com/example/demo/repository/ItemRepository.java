package com.example.demo.repository;

import com.example.demo.jpa.ItemJpa;
import com.example.demo.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ItemRepository extends JpaRepository<ItemJpa, UUID> {
}
