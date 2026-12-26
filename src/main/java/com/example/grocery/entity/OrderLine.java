package com.example.grocery.entity;

import java.math.BigDecimal;

public record OrderLine(String groceryItemId, String name, BigDecimal unitPrice, Integer quantity) {
    public static OrderLine from(GroceryItem item, Integer quantity) {
        return new OrderLine(item.getId(), item.getName(), item.getPrice(), quantity);
    }
}
