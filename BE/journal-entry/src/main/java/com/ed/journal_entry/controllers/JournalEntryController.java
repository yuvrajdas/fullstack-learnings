package com.ed.journal_entry.controllers;

import java.util.*;
import java.util.stream.Collectors;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ed.journal_entry.entity.JournalEntity;
import com.ed.journal_entry.entity.UserEntity;
import com.ed.journal_entry.services.JournalEntryService;
import com.ed.journal_entry.services.UserService;

@RestController 
@RequestMapping("/journal")
public class JournalEntryController {
    
    @Autowired
    private JournalEntryService jes;

    @Autowired
    private UserService userService;

    // Logger logger = LoggerFactory.getLogger(JournalEntryController.class);
    
    @GetMapping
    public ResponseEntity<List<JournalEntity>> getEntries(){
        try{
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String userName = auth.getName();
            UserEntity user = userService.getUserByName(userName);
            List<JournalEntity> je = user.getJournalEntries();
            return new ResponseEntity<>( je, HttpStatus.OK);
        }catch(Exception e){
            return  new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping
    public ResponseEntity<JournalEntity> addEntry(@RequestBody JournalEntity je){
        try{ 
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String userName = auth.getName();
            JournalEntity jeRes = jes.addEntry(je, userName);
            return  new ResponseEntity<>(jeRes, HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("{eId}")
    public ResponseEntity<JournalEntity> getEntryById(@PathVariable ObjectId eId){
        try{
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String userName = auth.getName();

            UserEntity user = userService.getUserByName(userName);
            List<JournalEntity> jeList = user.getJournalEntries();
            
            List<JournalEntity> filteredList = jeList.stream().filter(x->x.getId().equals(eId)).collect(Collectors.toList());
            if(!filteredList.isEmpty()){
                JournalEntity jer = jes.getJournalEntryById(eId);
                return  new ResponseEntity<>(jer, HttpStatus.OK);
            }else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("{eId}")
    public ResponseEntity<JournalEntity> deleteEntryById( @PathVariable ObjectId eId){
         try{
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String userName = auth.getName();
            JournalEntity jer = jes.deleteEntry(eId, userName);
            return  new ResponseEntity<>(jer, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("{eId}")
    public ResponseEntity<JournalEntity> updateEntryById(@RequestBody JournalEntity je, @PathVariable ObjectId eId){
        try{
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String userName = auth.getName();
            JournalEntity jer = jes.updateEntry(je, eId, userName);
            return  new ResponseEntity<>(jer, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
