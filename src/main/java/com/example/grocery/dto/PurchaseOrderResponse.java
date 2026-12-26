package com.example.grocery.dto;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import com.example.grocery.entity.OrderLine;
import com.example.grocery.entity.PurchaseOrder;

public record PurchaseOrderResponse(
        String id,
        String customerId,
        String customerName,
        Instant createdAt,
        List<OrderLineResponse> items) {
    public static PurchaseOrderResponse from(PurchaseOrder order) {
        List<OrderLineResponse> items = new ArrayList<>();
        for (OrderLine item : order.getItems()) {
            items.add(OrderLineResponse.from(item));
        }
        return new PurchaseOrderResponse(order.getId(), order.getCustomerId(), order.getCustomerName(),
                order.getCreatedAt(), List.copyOf(items));
    }
}
