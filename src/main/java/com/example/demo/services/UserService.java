package com.example.demo.services;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entities.User;
import com.example.demo.repos.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private EmailService emailService;

    @Autowired
    private BCryptPasswordEncoder encoder;
    
    public User registerUser(User user) {
    	Optional <User> existingUser =
    	            userRepository.findByUsername(user.getUsername());

    	    if (existingUser.isPresent()) {
    	        throw new RuntimeException("Username already exists");
    	    }
    	 Optional<User> existingEmail =
    	            userRepository.findByEmail(user.getEmail());

    	    if (existingEmail.isPresent()) {
    	        throw new RuntimeException(
    	            "Email already exists");
    	    }

        String encryptedPassword =
                encoder.encode(user.getPassword());

        user.setPassword(encryptedPassword);
        
        user.setVerified(false);

        user.setVerificationToken(
                UUID.randomUUID().toString());
       
        
        
        User savedUser = userRepository.save(user);
        
        emailService.sendVerificationEmail(savedUser);

        return savedUser;

    }

    public boolean login(String username, String password) {

        Optional <User> user = userRepository.findByUsername(username);

        if (user.isEmpty()) {
        	throw new RuntimeException(
					"User does not exist");
        }
        
        if (!user.get().isVerified()) {
            throw new RuntimeException(
					"Please verify your email before logging in");
        }
        
        if (!encoder.matches(
                password,
                user.get().getPassword())) {

            throw new RuntimeException(
                    "Incorrect password.");
        }

        return true;

    }
    
    public User verifyEmail(String token) {

        Optional<User> userOpt =
            userRepository.findByVerificationToken(token);

        if(userOpt.isEmpty()) {
            throw new RuntimeException(
                "Invalid verification token");
        }

        User user = userOpt.get();

        user.setVerified(true);
        user.setVerificationToken(null);
       
        return userRepository.save(user);

        
       


    }
    
 
    
}
