package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Transaction;
import com.example.demo.entities.TransactionType;
import com.example.demo.repos.TransactionRepository;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repository;

    public double calculateIncome(
            String username) {

        return repository.findByUsername(username)
                .stream()
                .filter(t ->
                        t.getType()
                        == TransactionType.INCOME)
                .mapToDouble(
                        Transaction::getAmount)
                .sum();
    }

    public double calculateExpenses(
            String username) {

        return repository.findByUsername(username)
                .stream()
                .filter(t ->
                        t.getType()
                        == TransactionType.EXPENSE)
                .mapToDouble(
                        Transaction::getAmount)
                .sum();
    }
    
    public boolean determineNecessity(
            String description) {

        String text =
                description.toLowerCase();

        return text.contains("rent")
                || text.contains("mortgage")
                || text.contains("groceries")
                || text.contains("grocery")
                || text.contains("utilities")
                || text.contains("insurance")
                || text.contains("medicine")
                || text.contains("gas")
                || text.contains("transportation");
    }
    
    public double getTotalIncome(String username) {

        return repository.findByUsername(username)
                .stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
    public double getTotalExpenses(String username) {

        return repository.findByUsername(username)
                .stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
}