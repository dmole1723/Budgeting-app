package com.example.demo.controllers;

import com.example.demo.services.TransactionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AnalyticsController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/analytics")
    public String analytics(HttpSession session, Model model) {

        String username =
                (String) session.getAttribute("loggedInUser");

        if (username == null) {
            return "redirect:/login";
        }

        double income =
                transactionService.getTotalIncome(username);

        double expenses =
                transactionService.getTotalExpenses(username);

        double balance = income - expenses;

        model.addAttribute("income", income);
        model.addAttribute("expenses", expenses);
        model.addAttribute("balance", balance);

        return "analytics";
    }
}