package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entities.User;
import com.example.demo.services.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;
    
    @PostMapping("/register")
    public String register(User user, Model model) {
    	

        try {

            userService.registerUser(user);
            

            model.addAttribute(
                "message",
                "Verification email sent. Please check your email.");

            return "verification-sent";

        } catch(RuntimeException e) {

            model.addAttribute(
                "error",
                e.getMessage());

            return "register";
        }
    }
    
    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password, 
            HttpSession session, 
            Model model) {
    	
    try {
    	

        boolean success =
                userService.login(username, password);

        if (success) {
        	 session.setAttribute(
        		        "loggedInUser",
        		        username);
        	 
            return "redirect:/dashboard";
        }
        
    } catch (RuntimeException e) {
        
        model.addAttribute(
                "error",
                e.getMessage());

        return "login";
    }
    model.addAttribute(
            "error",
            "Invalid username or password");
    return "login";

      
    }
    
    @GetMapping("/verify")
    public String verifyEmail(
            @RequestParam String token,
            Model model) {
    try {

        User verifiedUser = 
        		userService.verifyEmail(token);

        model.addAttribute(
            "username",
            verifiedUser.getUsername());
            

        return "verification-success";
        
    } catch (RuntimeException e) {

		model.addAttribute(
			"error",
			e.getMessage());

		return "verification-error";
	}
}
    
    @GetMapping("/logout")
    public String logout(
            HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }
    
}