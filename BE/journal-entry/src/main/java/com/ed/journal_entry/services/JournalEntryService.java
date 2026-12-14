package com.ed.journal_entry.services;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.ed.journal_entry.entity.JournalEntity;
import com.ed.journal_entry.repository.JournalEnteryRepository;

@Component
public class JournalEntryService {
    
    @Autowired
    private JournalEnteryRepository jeRepo;


    public List<JournalEntity> getAllEntries(){
        return jeRepo.findAll();
    }

    public JournalEntity getJournalEntryById(ObjectId id){
        return  jeRepo.findById(id).orElse(null);
    }

    public JournalEntity addEntry(JournalEntity jEntry){
        jEntry.setDatetime(LocalDateTime.now());
        jeRepo.save(jEntry);
        return jEntry;
    }
    
    public JournalEntity updateEntry(JournalEntity jEntry, ObjectId eId){
        JournalEntity je = getJournalEntryById(eId);
        if(je != null){
            je.setContent(jEntry.getContent()!=null && !jEntry.getContent().equals("")? jEntry.getContent() : je.getContent());
            je.setTitle(jEntry.getTitle()!=null && !jEntry.getTitle().equals("") ? jEntry.getTitle() : je.getTitle());
            je.setDatetime(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));
            jeRepo.save(je);
        }
        return je;
    }

    public JournalEntity deleteEntry(ObjectId id){
        JournalEntity je = jeRepo.findById(id).orElse(null);

        if(je!=null){
            jeRepo.deleteById(id);
            return je;
        }
        return null;
    }
}
