package com.example.grocery.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.grocery.entity.Customer;

public interface CustomerRepository extends MongoRepository<Customer, String> {
}
