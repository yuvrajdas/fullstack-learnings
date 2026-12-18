package com.ed.journal_entry.controllers;

import java.util.*;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    
    @GetMapping("{userName}")
    public ResponseEntity<List<JournalEntity>> getEntries(@PathVariable String userName){
        try{
            UserEntity user = userService.getUserByName(userName);
            List<JournalEntity> je = user.getJournalEntries();
            return new ResponseEntity<>( je, HttpStatus.OK);
        }catch(Exception e){
            return  new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("{userName}")
    public ResponseEntity<JournalEntity> addEntry(@RequestBody JournalEntity je, @PathVariable String userName){
        try{ 
            JournalEntity jeRes = jes.addEntry(je, userName);
            return  new ResponseEntity<>(jeRes, HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("id/{eId}")
    public ResponseEntity<JournalEntity> getEntryById(@PathVariable ObjectId eId){
        try{
            JournalEntity jer = jes.getJournalEntryById(eId);
            return  new ResponseEntity<>(jer, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("{userName}/{eId}")
    public ResponseEntity<JournalEntity> deleteEntryById(@PathVariable String userName, @PathVariable ObjectId eId){
         try{
            JournalEntity jer = jes.deleteEntry(eId, userName);
            return  new ResponseEntity<>(jer, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("{userName}/{eId}")
    public ResponseEntity<JournalEntity> updateEntryById(@RequestBody JournalEntity je, @PathVariable ObjectId eId, @PathVariable String userName){
        try{
            JournalEntity jer = jes.updateEntry(je, eId, userName);
            return  new ResponseEntity<>(jer, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
