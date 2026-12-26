package com.example.grocery.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.grocery.dto.GroceryItemRequest;
import com.example.grocery.dto.GroceryItemResponse;
import com.example.grocery.service.GroceryItemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/grocery-items")
public class GroceryItemController {
    private final GroceryItemService service;

    public GroceryItemController(GroceryItemService service) {
        this.service = service;
    }

    @GetMapping
    public List<GroceryItemResponse> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public GroceryItemResponse findById(@PathVariable String id) { return service.findById(id); }

    @PostMapping
    public ResponseEntity<GroceryItemResponse> create(@Valid @RequestBody GroceryItemRequest request) {
        GroceryItemResponse created = service.create(request);
        return ResponseEntity.created(URI.create("/api/grocery-items/" + created.id())).body(created);
    }

    @PutMapping("/{id}")
    public GroceryItemResponse update(@PathVariable String id, @Valid @RequestBody GroceryItemRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
