package com.example.grocery.dto;

import java.math.BigDecimal;

import com.example.grocery.entity.GroceryItem;

public record GroceryItemResponse(String id, String name, String description, BigDecimal price, Integer stockQuantity) {
    public static GroceryItemResponse from(GroceryItem item) {
        return new GroceryItemResponse(item.getId(), item.getName(), item.getDescription(),
                item.getPrice(), item.getStockQuantity());
    }
}
