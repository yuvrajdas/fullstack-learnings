package com.ed.journal_entry.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ed.journal_entry.entity.UserEntity;
import com.ed.journal_entry.services.UserService;

@RestController
public class PublicController {

    @Autowired 
    private UserService userService;

    
    @GetMapping("/health-check")
    private String getData(){
        return "Server is running.";
    }

    @PostMapping("/create-user")
    public UserEntity addNewUser(@RequestBody UserEntity user){
        // return userService.saveUser(user);
        return userService.saveNewUser(user);
    }

}
