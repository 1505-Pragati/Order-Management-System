package com.example.grocery.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.grocery.dto.OrderLineRequest;
import com.example.grocery.dto.PurchaseOrderRequest;
import com.example.grocery.dto.PurchaseOrderResponse;
import com.example.grocery.entity.Customer;
import com.example.grocery.entity.GroceryItem;
import com.example.grocery.entity.OrderLine;
import com.example.grocery.entity.PurchaseOrder;
import com.example.grocery.exception.ResourceNotFoundException;
import com.example.grocery.repository.CustomerRepository;
import com.example.grocery.repository.GroceryItemRepository;
import com.example.grocery.repository.PurchaseOrderRepository;

@Service
public class PurchaseOrderService {
    private final PurchaseOrderRepository orders;
    private final CustomerRepository customers;
    private final GroceryItemRepository items;

    public PurchaseOrderService(PurchaseOrderRepository orders, CustomerRepository customers,
            GroceryItemRepository items) {
        this.orders = orders;
        this.customers = customers;
        this.items = items;
    }

    public List<PurchaseOrderResponse> findAll() {
        List<PurchaseOrderResponse> response = new ArrayList<>();
        for (PurchaseOrder order : orders.findAll()) {
            response.add(PurchaseOrderResponse.from(order));
        }
        return response;
    }

    public PurchaseOrderResponse findById(String id) {
        return PurchaseOrderResponse.from(getOrder(id));
    }

    public PurchaseOrderResponse create(PurchaseOrderRequest request) {
        Customer customer = getCustomer(request.customerId());
        PurchaseOrder order = new PurchaseOrder(customer.getId(), customer.getName());
        order.replaceItems(toOrderLines(request.items()));
        return PurchaseOrderResponse.from(orders.save(order));
    }

    public PurchaseOrderResponse update(String id, PurchaseOrderRequest request) {
        PurchaseOrder order = getOrder(id);
        Customer customer = getCustomer(request.customerId());
        order.setCustomer(customer.getId(), customer.getName());
        order.replaceItems(toOrderLines(request.items()));
        return PurchaseOrderResponse.from(orders.save(order));
    }

    public void delete(String id) {
        orders.delete(getOrder(id));
    }

    private List<OrderLine> toOrderLines(List<OrderLineRequest> requestedItems) {
        List<OrderLine> orderLines = new ArrayList<>();
        for (OrderLineRequest line : requestedItems) {
            orderLines.add(OrderLine.from(getGroceryItem(line.groceryItemId()), line.quantity()));
        }
        return List.copyOf(orderLines);
    }

    private Customer getCustomer(String id) {
        return customers.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer", id));
    }

    private GroceryItem getGroceryItem(String id) {
        return items.findById(id).orElseThrow(() -> new ResourceNotFoundException("Grocery item", id));
    }

    private PurchaseOrder getOrder(String id) {
        return orders.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order", id));
    }
}
