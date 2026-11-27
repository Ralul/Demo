package com.example.demo.controller;

import com.example.demo.dto.ItemDto;
import com.example.demo.dto.ItemRequestDto;
import com.example.demo.mapper.ItemDtoMapper;
import com.example.demo.service.ItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("items")
public class ItemController {
    private final ItemService itemService;
    private final ItemDtoMapper mapper;

    public ItemController(ItemService itemService, ItemDtoMapper itemMapper) {
        this.itemService = itemService;
        this.mapper = itemMapper;
    }

    @GetMapping()
    public List<ItemDto> GetItems() {
        return this.itemService.getAll().stream().map(this.mapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public ItemDto GetItemById(@PathVariable UUID id) {
        return this.mapper.toDto(this.itemService.getById(id));
    }

    @PostMapping()
    public ItemDto PostItem(@RequestBody ItemRequestDto request) {
        return this.mapper.toDto(this.itemService.Create(this.mapper.fromRequestDto(request)));
    }

    @PutMapping("/{id}")
    public ItemDto UpdateItem(@RequestBody ItemRequestDto request, @PathVariable UUID id) {
        return this.mapper.toDto(this.itemService.Update(mapper.fromRequestDto(request, id)));
    }

    @DeleteMapping("/{id}")
    public void DeleteItem(@PathVariable UUID id) {
        this.itemService.Delete(id);
    }
}
