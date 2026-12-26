package com.example.grocery.dto;

import java.math.BigDecimal;

import com.example.grocery.entity.OrderLine;

public record OrderLineResponse(String groceryItemId, String name, BigDecimal unitPrice, Integer quantity) {
    public static OrderLineResponse from(OrderLine item) {
        return new OrderLineResponse(item.groceryItemId(), item.name(), item.unitPrice(), item.quantity());
    }
}
