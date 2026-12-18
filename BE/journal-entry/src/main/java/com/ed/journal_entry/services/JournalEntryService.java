package com.ed.journal_entry.services;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ed.journal_entry.entity.JournalEntity;
import com.ed.journal_entry.entity.UserEntity;
import com.ed.journal_entry.repository.JournalEnteryRepository;

@Component
public class JournalEntryService {
    
    @Autowired
    private JournalEnteryRepository jeRepo;

    @Autowired
    private UserService userService;

    public List<JournalEntity> getAllEntries(){
        return jeRepo.findAll();
    }

    public JournalEntity getJournalEntryById(ObjectId id){
        return  jeRepo.findById(id).orElse(null);
    }

    @Transactional
    public JournalEntity addEntry(JournalEntity jEntry, String userName){
        jEntry.setDatetime(LocalDateTime.now());
        JournalEntity savedJe = jeRepo.save(jEntry);
        
        UserEntity user = userService.getUserByName(userName);
        List<JournalEntity> je = user.getJournalEntries();
        je.add(savedJe);

        userService.saveUser(user);

        return savedJe;
    }
    
    public JournalEntity addEntryByUser(JournalEntity jEntry, String userName){
        return  jeRepo.save(jEntry);
    }
    public JournalEntity updateEntry(JournalEntity jEntry, ObjectId eId, String userName){
        JournalEntity je = getJournalEntryById(eId);
        if(je != null){
            je.setContent(jEntry.getContent()!=null && !jEntry.getContent().equals("")? jEntry.getContent() : je.getContent());
            je.setTitle(jEntry.getTitle()!=null && !jEntry.getTitle().equals("") ? jEntry.getTitle() : je.getTitle());
            je.setDatetime(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));
            addEntryByUser(je, userName);
        }
        return je;
    }

    public JournalEntity deleteEntry(ObjectId id, String userName){
        JournalEntity je = jeRepo.findById(id).orElse(null);
        UserEntity user = userService.getUserByName(userName);
        user.getJournalEntries().removeIf(x->x.getId().equals(id));
        userService.saveUser(user);
        if(je!=null){
            jeRepo.deleteById(id);
            return je;
        }
        return null;
    }
}
