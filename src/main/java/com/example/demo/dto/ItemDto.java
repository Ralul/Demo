package com.example.demo.dto;

import com.example.demo.model.Audit;
import java.util.UUID;
import java.util.Set;

public record ItemDto(UUID id, String title, String description, boolean done, UUID userId, Set<UUID> tagIds, Audit audit) {
}
