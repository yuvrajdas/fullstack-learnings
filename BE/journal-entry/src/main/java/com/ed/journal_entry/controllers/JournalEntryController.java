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
import com.ed.journal_entry.services.JournalEntryService;

@RestController 
@RequestMapping("/journal")
public class JournalEntryController {
    
    @Autowired
    private JournalEntryService jes;

    
    @GetMapping
    public ResponseEntity<List<JournalEntity>> getEntries(){
        try{
            List<JournalEntity> je =  jes.getAllEntries();
            return new ResponseEntity<>( je, HttpStatus.OK);
        }catch(Exception e){
            return  new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping
    public ResponseEntity<JournalEntity> addEntry(@RequestBody JournalEntity je){
        try{
            JournalEntity jeRes = jes.addEntry(je);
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

    @DeleteMapping("id/{eId}")
    public ResponseEntity<JournalEntity> deleteEntryById(@PathVariable ObjectId eId){
         try{
            JournalEntity jer = jes.deleteEntry(eId);
            return  new ResponseEntity<>(jer, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("id/{eId}")
    public ResponseEntity<JournalEntity> updateEntryById(@RequestBody JournalEntity je, @PathVariable ObjectId eId){
        try{
            JournalEntity jer = jes.updateEntry(je, eId);
            return  new ResponseEntity<>(jer, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
