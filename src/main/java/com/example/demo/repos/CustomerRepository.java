package com.example.demo.repos;

import com.example.demo.entities.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CustomerRepository extends MongoRepository<Customer, String> {
    // MongoRepository already provides findAll(), save(), etc.
}