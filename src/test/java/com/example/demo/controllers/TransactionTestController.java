package com.example.demo.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import jakarta.servlet.http.HttpSession;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.demo.entities.Transaction;
import com.example.demo.repos.TransactionRepository;
import com.example.demo.services.GoalService;

public class TransactionTestController {

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private GoalService goalService;

    @Mock
    private HttpSession session;

    @InjectMocks
    private TransactionController controller;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void saveIncome_WhenUserLoggedIn_ShouldRedirectDashboard() {

        when(session.getAttribute("loggedInUser"))
                .thenReturn("testuser");

        Transaction transaction = new Transaction();
        transaction.setId("1");

        when(transactionRepository.save(any(Transaction.class)))
                .thenReturn(transaction);

        String result = controller.saveIncome(
                "Salary",
                1000.0,
                session);

        assertEquals("redirect:/dashboard", result);
    }

    @Test
    void saveIncome_WhenUserNotLoggedIn_ShouldRedirectLogin() {

        when(session.getAttribute("loggedInUser"))
                .thenReturn(null);

        String result = controller.saveIncome(
                "Salary",
                1000.0,
                session);

        assertEquals("redirect:/login", result);
    }

    @Test
    void deleteTransaction_ShouldRedirectDashboard() {

        String result = controller.deleteTransaction("123");

        verify(transactionRepository).deleteById("123");

        assertEquals("redirect:/dashboard", result);
    }
}