package com.example.demo.dto;

import com.example.demo.model.Audit;
import java.util.UUID;

public record TagDto(UUID id, String title, Audit audit) {
}
