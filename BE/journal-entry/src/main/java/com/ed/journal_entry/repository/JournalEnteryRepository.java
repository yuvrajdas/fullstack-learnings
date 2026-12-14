package com.ed.journal_entry.repository;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.ed.journal_entry.entity.JournalEntity;


public interface JournalEnteryRepository extends MongoRepository<JournalEntity, ObjectId> {

}   
