package com.example.demo.repos;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.demo.entities.Transaction;

public interface TransactionRepository
        extends MongoRepository<Transaction, String> {

    List<Transaction> findByUsername(
            String username);
}
