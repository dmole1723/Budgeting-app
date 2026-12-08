package com.example.demo.services;

import com.example.demo.repos.HelloWorldRepository;

public class HelloWorldService {
    private final HelloWorldRepository helloWorldRepository = new HelloWorldRepository();

    public String getHelloMessage() {
        return helloWorldRepository.getHelloMessage();
    }
}