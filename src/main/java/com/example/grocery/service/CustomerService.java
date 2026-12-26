package com.example.grocery.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.grocery.dto.CustomerRequest;
import com.example.grocery.dto.CustomerResponse;
import com.example.grocery.entity.Customer;
import com.example.grocery.exception.ResourceConflictException;
import com.example.grocery.exception.ResourceNotFoundException;
import com.example.grocery.repository.CustomerRepository;
import com.example.grocery.repository.PurchaseOrderRepository;

@Service
public class CustomerService {
    private final CustomerRepository customers;
    private final PurchaseOrderRepository orders;

    public CustomerService(CustomerRepository customers, PurchaseOrderRepository orders) {
        this.customers = customers;
        this.orders = orders;
    }

    public List<CustomerResponse> findAll() {
        List<CustomerResponse> response = new ArrayList<>();
        for (Customer customer : customers.findAll()) {
            response.add(CustomerResponse.from(customer));
        }
        return response;
    }

    public CustomerResponse findById(String id) {
        return CustomerResponse.from(getCustomer(id));
    }

    public CustomerResponse create(CustomerRequest request) {
        return CustomerResponse.from(customers.save(new Customer(
                request.name(), request.email(), request.phone(), request.address())));
    }

    public CustomerResponse update(String id, CustomerRequest request) {
        Customer customer = getCustomer(id);
        customer.update(request.name(), request.email(), request.phone(), request.address());
        return CustomerResponse.from(customers.save(customer));
    }

    public void delete(String id) {
        if (orders.existsByCustomerId(id)) {
            throw new ResourceConflictException("Customer is referenced by an existing order");
        }
        customers.delete(getCustomer(id));
    }

    private Customer getCustomer(String id) {
        return customers.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer", id));
    }
}
