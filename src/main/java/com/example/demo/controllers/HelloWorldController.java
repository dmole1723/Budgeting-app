package com.example.demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.services.HelloWorldService;

@RestController
public class HelloWorldController {
    private final HelloWorldService helloWorldService = new HelloWorldService();

    @GetMapping("/hello")
    public String hello() {
        return helloWorldService.getHelloMessage();
    }
}