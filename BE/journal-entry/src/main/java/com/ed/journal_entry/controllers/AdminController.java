package com.ed.journal_entry.controllers;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ed.journal_entry.entity.UserEntity;
import com.ed.journal_entry.services.UserService;

@RestController
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private UserService userService;

    @GetMapping("get-all-users")
    private List<UserEntity> fetchAllUsers(){
        return userService.getAllUsers();
    }

    @PostMapping("create-admin-user")
    private UserEntity creteAdminUser(@RequestBody UserEntity user){
        return userService.saveAdminUser(user);
    }

}
