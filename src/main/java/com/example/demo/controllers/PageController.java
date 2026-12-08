package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.repos.TransactionRepository;
import com.example.demo.services.GoalService;
import com.example.demo.services.TransactionService;

import jakarta.servlet.http.HttpSession;

@Controller
public class PageController {
	 @Autowired
	 private TransactionService transactionService;
	 
	 @Autowired
	 private GoalService goalService;
	 
	 @Autowired
	 private TransactionRepository transactionRepository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/help")
    public String help() {
        return "help";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    @GetMapping("/register")
    public String register() {
        return "register";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(
            HttpSession session,
            Model model) {
    	
    	String username =
    	        (String) session.getAttribute("loggedInUser");

    	String displayName = username;

    	if (displayName != null && !displayName.isEmpty()) {
    	    displayName =
    	            displayName.substring(0, 1).toUpperCase()
    	            + displayName.substring(1).toLowerCase();
    	}

    	 if (username == null) {
    	        return "redirect:/login";
    	    }
    	 
        model.addAttribute(
    		    "username",
    		    username);
        
        double income =
                transactionService.calculateIncome(username);

        double expenses =
                transactionService.calculateExpenses(username);

        double savings =
                income - expenses;

        model.addAttribute("username", displayName);
        model.addAttribute("income", income);
        model.addAttribute("expenses", expenses);
        model.addAttribute("savings", savings);
        
        model.addAttribute(
                "transactions",
                transactionRepository.findByUsername(username));

        model.addAttribute(
                "goals",
                goalService.getGoalsByUsername(username));
        
        model.addAttribute(
                "warning",
                session.getAttribute("warning"));

        session.removeAttribute("warning");



        return "dashboard";
    }
    

  
}