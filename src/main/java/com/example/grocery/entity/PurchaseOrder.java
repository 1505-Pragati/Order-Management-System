package com.example.grocery.entity;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("grocery_orders")
public class PurchaseOrder {
    @Id
    private String id;

    private String customerId;
    private String customerName;

    private List<OrderLine> items = new ArrayList<>();

    private Instant createdAt;

    protected PurchaseOrder() {
    }

    public PurchaseOrder(String customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.createdAt = Instant.now();
    }

    public String getId() { return id; }
    public String getCustomerId() { return customerId; }
    public String getCustomerName() { return customerName; }
    public List<OrderLine> getItems() { return items; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCustomer(String customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public void replaceItems(List<OrderLine> newItems) {
        this.items = new ArrayList<>(newItems);
    }
}
