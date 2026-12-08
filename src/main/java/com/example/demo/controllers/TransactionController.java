package com.example.demo.controllers;

import java.security.Principal;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;

import com.example.demo.entities.Transaction;
import com.example.demo.entities.TransactionType;
import com.example.demo.repos.TransactionRepository;
import com.example.demo.services.GoalService;

@Controller
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
    private GoalService goalService;

    @GetMapping("/add-income")
    public String addIncomePage() {
        return "add-income";
    }

    @GetMapping("/add-expense")
    public String addExpensePage() {
        return "add-expense";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteTransaction(
            @PathVariable String id) {

        transactionRepository.deleteById(id);

        return "redirect:/dashboard";
    }
    
    @GetMapping("/edit/{id}")
    public String editTransaction(
            @PathVariable String id,
            Model model) {

        Transaction transaction =
                transactionRepository.findById(id)
                        .orElseThrow();

        model.addAttribute(
                "transaction",
                transaction);

        return "edit-transaction";
    }

    @PostMapping("/save-income")
    public String saveIncome(
            @RequestParam String description,
            @RequestParam Double amount,
            HttpSession session) {
    		
    	 String username =
    	            (String) session.getAttribute("loggedInUser");
    	 System.out.println("SESSION USER = " + session.getAttribute("loggedInUser"));

    	    if (username == null) {
    	        return "redirect:/login";
    	    }
    	
        Transaction transaction = new Transaction();

        transaction.setUsername(username);
        transaction.setDescription(description);
        transaction.setAmount(amount);
        transaction.setType(TransactionType.INCOME);
        transaction.setTransactionDate(LocalDate.now());
        
        System.out.println("BEFORE SAVE");

        Transaction saved =
                transactionRepository.save(transaction);

        System.out.println("AFTER SAVE");
        System.out.println("ID = " + saved.getId());
        return "redirect:/dashboard";
    }

    @PostMapping("/save-expense")
    public String saveExpense(
            @RequestParam String description,
            @RequestParam Double amount,
            HttpSession session) {

    	String username =
                (String) session.getAttribute("loggedInUser");

        if (username == null) {
            return "redirect:/login";
        }
        
        String desc = description.toLowerCase();

        boolean unnecessaryExpense =

                desc.contains("party")
                || desc.contains("alcohol")
                || desc.contains("gaming")
                || desc.contains("vacation")
                || desc.contains("concert")
                || desc.contains("cinema")
                || desc.contains("luxury");

        if (unnecessaryExpense && amount > 200) {

            session.setAttribute(
                    "warning",
                    "⚠ Spending $" + amount +
                    " on '" + description +
                    "' may delay your savings goals.");
        }
        
        Transaction transaction = new Transaction();
        

        transaction.setUsername(username);
        transaction.setDescription(description);
        transaction.setAmount(amount);
        transaction.setType(TransactionType.EXPENSE);
        transaction.setTransactionDate(LocalDate.now());

        System.out.println("BEFORE EXPENSE SAVE");

        Transaction saved =
                transactionRepository.save(transaction);

        System.out.println("AFTER EXPENSE SAVE");
        System.out.println("ID = " + saved.getId());


        return "redirect:/dashboard";
    }
    
    @PostMapping("/update")
    public String updateTransaction(
            @RequestParam String id,
            @RequestParam String description,
            @RequestParam Double amount) {

        Transaction transaction =
                transactionRepository.findById(id)
                        .orElseThrow();

        transaction.setDescription(description);
        transaction.setAmount(amount);

        transactionRepository.save(transaction);

        return "redirect:/dashboard";
    }
}
        
