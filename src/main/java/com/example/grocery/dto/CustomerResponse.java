package com.example.grocery.dto;

import com.example.grocery.entity.Customer;

public record CustomerResponse(String id, String name, String email, String phone, String address) {
    public static CustomerResponse from(Customer customer) {
        return new CustomerResponse(customer.getId(), customer.getName(), customer.getEmail(),
                customer.getPhone(), customer.getAddress());
    }
}
