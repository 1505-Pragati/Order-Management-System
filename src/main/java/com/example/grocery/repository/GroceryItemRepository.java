package com.example.grocery.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.grocery.entity.GroceryItem;

public interface GroceryItemRepository extends MongoRepository<GroceryItem, String> {
}
