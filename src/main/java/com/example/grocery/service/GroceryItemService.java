package com.example.grocery.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.grocery.dto.GroceryItemRequest;
import com.example.grocery.dto.GroceryItemResponse;
import com.example.grocery.entity.GroceryItem;
import com.example.grocery.exception.ResourceConflictException;
import com.example.grocery.exception.ResourceNotFoundException;
import com.example.grocery.repository.GroceryItemRepository;
import com.example.grocery.repository.PurchaseOrderRepository;

@Service
public class GroceryItemService {
    private final GroceryItemRepository items;
    private final PurchaseOrderRepository orders;

    public GroceryItemService(GroceryItemRepository items, PurchaseOrderRepository orders) {
        this.items = items;
        this.orders = orders;
    }

    public List<GroceryItemResponse> findAll() {
        List<GroceryItemResponse> response = new ArrayList<>();
        for (GroceryItem item : items.findAll()) {
            response.add(GroceryItemResponse.from(item));
        }
        return response;
    }

    public GroceryItemResponse findById(String id) {
        return GroceryItemResponse.from(getItem(id));
    }

    public GroceryItemResponse create(GroceryItemRequest request) {
        return GroceryItemResponse.from(items.save(new GroceryItem(
                request.name(), request.description(), request.price(), request.stockQuantity())));
    }

    public GroceryItemResponse update(String id, GroceryItemRequest request) {
        GroceryItem item = getItem(id);
        item.update(request.name(), request.description(), request.price(), request.stockQuantity());
        return GroceryItemResponse.from(items.save(item));
    }

    public void delete(String id) {
        if (orders.existsByItemsGroceryItemId(id)) {
            throw new ResourceConflictException("Grocery item is referenced by an existing order");
        }
        items.delete(getItem(id));
    }

    private GroceryItem getItem(String id) {
        return items.findById(id).orElseThrow(() -> new ResourceNotFoundException("Grocery item", id));
    }
}
