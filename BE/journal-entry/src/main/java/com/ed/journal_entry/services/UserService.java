package com.ed.journal_entry.services;

import java.util.Arrays;
import java.util.List;

import org.apache.tomcat.jni.User;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ed.journal_entry.entity.UserEntity;
import com.ed.journal_entry.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Component
public class UserService {
    
    public static final BCryptPasswordEncoder bcPassword = new BCryptPasswordEncoder();
    @Autowired
    private UserRepository userRepository;


    public UserEntity saveUser(UserEntity user){
        return userRepository.save(user);
    }

    public UserEntity saveNewUser(UserEntity user){
        user.setPassword(bcPassword.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER"));
        return userRepository.save(user);
    }

    public UserEntity saveAdminUser(UserEntity user){
        user.setPassword(bcPassword.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER", "ADMIN"));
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
