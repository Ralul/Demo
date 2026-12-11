package com.example.demo.dto;

import com.example.demo.model.Audit;
import java.util.UUID;

public record UserDto(UUID id, String name, Audit audit) {
}
