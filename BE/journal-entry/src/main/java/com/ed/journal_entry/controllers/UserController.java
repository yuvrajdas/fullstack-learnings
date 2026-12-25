package com.ed.journal_entry.controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ed.journal_entry.services.UserService;
import com.ed.journal_entry.entity.UserEntity;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/users")
public class UserController {
    
    @Autowired 
    private UserService userService;

    @GetMapping
    public UserEntity findUserByUserName(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String userName = auth.getName();
        return userService.getUserByName(userName);
    }

    @PutMapping
    public UserEntity updateUser(@RequestBody UserEntity user){

        Authentication a =  SecurityContextHolder.getContext().getAuthentication();
        String userName = a.getName();

        UserEntity userExist = userService.getUserByName(userName);
        if(userExist != null){
            userExist.setUserName(user.getUserName() != null && !user.getUserName().equals("")? user.getUserName() :userExist.getUserName());
            userExist.setPassword(user.getPassword() != null && !user.getPassword().equals("")? user.getPassword() :userExist.getPassword());
            userService.updateUser(userExist);
            return userExist;
        }
        return null;
    }

    @DeleteMapping
    public boolean deleteUser(){
        Authentication auth =  SecurityContextHolder.getContext().getAuthentication();
        String userName = auth.getName();
        userService.deleteUser(userName);
        return true;
    }

}
