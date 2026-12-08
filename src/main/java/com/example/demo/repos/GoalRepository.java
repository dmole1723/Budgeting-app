package com.example.demo.repos;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.demo.entities.FinancialGoal;

public interface GoalRepository
        extends MongoRepository<FinancialGoal, String> {

    List<FinancialGoal> findByUsername(
            String username);

}