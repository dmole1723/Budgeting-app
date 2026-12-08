package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.demo.entities.User;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendVerificationEmail(User user) {

        String link =
            "http://localhost:8080/users/verify?token="
            + user.getVerificationToken();

        System.out.println("==== EMAIL SERVICE ====");
        System.out.println("Sending to: " + user.getEmail());
        System.out.println("Verification Link: " + link);

        SimpleMailMessage mail =
            new SimpleMailMessage();

        mail.setTo(user.getEmail());
        
        System.out.println(
                "SENDING EMAIL TO = "
                + user.getEmail());

        mail.setSubject(
            "Verify your Budgeting App account");

        mail.setText(
            "Click the link below:\n\n" + link);

        mailSender.send(mail);

        System.out.println("Email sent successfully");
    }
}