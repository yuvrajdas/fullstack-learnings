package com.ed.journal_entry.services;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ed.journal_entry.entity.UserEntity;
import com.ed.journal_entry.repository.UserRepository;

@Component
public class UserService {
    
    @Autowired
    private UserRepository userRepository;


    public UserEntity saveUser(UserEntity user){
        return userRepository.save(user);
    }

    public UserEntity getUserByName(String userNmae){
        return userRepository.findByUserName(userNmae);
    }

    public List<UserEntity> getAllUsers(){
        return userRepository.findAll();
    }
    
    public void deleteUser(String userName){
        userRepository.deleteByUserName(userName);
    }

    public UserEntity updateUser(UserEntity user){
        return userRepository.save(user);
    }
    
}
