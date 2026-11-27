package com.example.demo.controller;

import com.example.demo.dto.TagDto;
import com.example.demo.dto.TagRequestDto;
import com.example.demo.mapper.TagDtoMapper;
import com.example.demo.service.TagService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("tags")
public class TagController {
    private final TagService service;
    private final TagDtoMapper mapper;

    public TagController(TagService service, TagDtoMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<TagDto> getAll() {
        return service.getAll().stream().map(mapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public TagDto getById(@PathVariable UUID id) {
        return mapper.toDto(service.getById(id));
    }

    @PostMapping
    public TagDto create(@RequestBody TagRequestDto request) {
        return mapper.toDto(service.create(mapper.fromRequestDto(request, null)));
    }

    @PutMapping("/{id}")
    public TagDto update(@PathVariable UUID id, @RequestBody TagRequestDto request) {
        return mapper.toDto(service.update(mapper.fromRequestDto(request, id)));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
