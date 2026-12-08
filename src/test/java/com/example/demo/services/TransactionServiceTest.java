package com.example.demo.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.demo.entities.Transaction;
import com.example.demo.entities.TransactionType;
import com.example.demo.repos.TransactionRepository;

public class TransactionServiceTest {

    @Mock
    private TransactionRepository repository;

    @InjectMocks
    private TransactionService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldCalculateCorrectBalance() {

        Transaction income = new Transaction();
        income.setAmount(3000.0);
        income.setType(TransactionType.INCOME);

        Transaction rent = new Transaction();
        rent.setAmount(1000.0);
        rent.setType(TransactionType.EXPENSE);

        Transaction groceries = new Transaction();
        groceries.setAmount(500.0);
        groceries.setType(TransactionType.EXPENSE);

        when(repository.findByUsername("testuser"))
                .thenReturn(List.of(
                        income,
                        rent,
                        groceries));

        double totalIncome =
                service.calculateIncome("testuser");

        double totalExpenses =
                service.calculateExpenses("testuser");

        double balance =
                totalIncome - totalExpenses;
        
        System.out.println("\n=== Scenario 1 ===");
        System.out.println("Income = " + totalIncome);
        System.out.println("Expenses = " + totalExpenses);
        System.out.println("Balance = " + balance);

        assertEquals(3000.0, totalIncome);
        assertEquals(1500.0, totalExpenses);
        assertEquals(1500.0, balance);
    }
    
    @Test
    void shouldCalculateBalanceWithPreviousSavings() {

        double previousSavings = 1500.0;

        Transaction income = new Transaction();
        income.setAmount(3000.0);
        income.setType(TransactionType.INCOME);

        Transaction expense = new Transaction();
        expense.setAmount(1500.0);
        expense.setType(TransactionType.EXPENSE);

        when(repository.findByUsername("testuser"))
                .thenReturn(List.of(income, expense));

        double totalIncome =
                service.calculateIncome("testuser");

        double totalExpenses =
                service.calculateExpenses("testuser");

        double finalBalance =
                previousSavings
                + totalIncome
                - totalExpenses;
        
        System.out.println("\n=== Scenario 2 ===");
        System.out.println("Previous Savings = $" + previousSavings);
        System.out.println("Income = $" + totalIncome);
        System.out.println("Expenses = $" + totalExpenses);
        System.out.println("Final Balance = $" + finalBalance);

        assertEquals(3000.0, finalBalance);
    }
}