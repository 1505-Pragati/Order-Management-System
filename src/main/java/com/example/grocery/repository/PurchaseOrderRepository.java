package com.example.grocery.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.grocery.entity.PurchaseOrder;

public interface PurchaseOrderRepository extends MongoRepository<PurchaseOrder, String> {
    boolean existsByCustomerId(String customerId);

    boolean existsByItemsGroceryItemId(String groceryItemId);
}
