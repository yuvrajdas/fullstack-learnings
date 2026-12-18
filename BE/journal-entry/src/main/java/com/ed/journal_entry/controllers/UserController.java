package com.ed.journal_entry.controllers;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ed.journal_entry.services.UserService;
import com.ed.journal_entry.entity.UserEntity;;

@RestController
@RequestMapping("/users")
public class UserController {
    
    @Autowired 
    private UserService userService;


    @GetMapping
    public List<UserEntity> getUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("{userName}")
    public UserEntity findUserById(@PathVariable String userName){
        return userService.getUserByName(userName);
    }

    @PostMapping
    public UserEntity addNewUser(@RequestBody UserEntity user){
        return userService.saveUser(user);
    }

    @PutMapping
    public UserEntity addUser(@RequestBody UserEntity user){
        UserEntity userExist = userService.getUserByName(user.getUserName());
        if(userExist != null){
            userExist.setUserName(user.getUserName() != null && !user.getUserName().equals("")? user.getUserName() :userExist.getUserName());
            userExist.setPassword(user.getPassword() != null && !user.getPassword().equals("")? user.getPassword() :userExist.getPassword());
            userService.updateUser(userExist);
            return userExist;
        }
        return null;
    }

    @DeleteMapping("{userName}")
    public boolean deleteUser(@PathVariable String userName){
        userService.deleteUser(userName);
        return true;
    }

}
