package com.ed.journal_entry.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.ed.journal_entry.entity.UserEntity;
import com.ed.journal_entry.repository.UserRepository;

@Component
public class UserDetailsServiceImp implements UserDetailsService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
        UserEntity usere = userRepository.findByUserName(username);

        if(usere !=null){
            UserDetails user = User.withUsername(usere.getUserName())
            .password(usere.getPassword())
            .roles(usere.getRoles().toArray(new String[0]))
            .build();

            return user;
        }

        return  null;
    }
    
}
