package com.example.ust.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    
    @GetMapping("/hello")

    public String hello(){
        return "Hello, Spring Boot!";
    }

    @GetMapping("/int")
    public int getInt(){
        return 10;
    }

    @GetMapping("/name")
    public String setName(){
        return "Nithinraj";
    }
}
