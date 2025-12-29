package com.example.autoconfigure.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MyService {    

@Autowired
    private final RestTemplate restTemplate;

    public MyService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void performAction() {
        System.out.println("\n--- MyService is performing an action ---");

        System.out.println("RestTemplate bean autowired successfully!");
        System.out.println("RestTemplate instance: " + restTemplate.getClass().getName());
        System.out.println("--- Action complete ---");
    }
}



