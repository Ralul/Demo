package com.example.demo.dto;

import java.util.Set;
import java.util.UUID;

public record ItemTagsDto(String title, String description, boolean done, UUID userId, Set<TagDto> tag) {

}
