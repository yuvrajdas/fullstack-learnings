package com.ed.journal_entry.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck {
    
    @GetMapping("/health-check")
    private String getData(){
        return "Server is running.";
    }
}
