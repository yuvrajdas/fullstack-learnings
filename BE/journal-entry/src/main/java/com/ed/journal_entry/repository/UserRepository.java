package com.ed.journal_entry.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.ed.journal_entry.entity.UserEntity;

public interface UserRepository extends MongoRepository<UserEntity, ObjectId> {

    UserEntity findByUserName(String username);

    void deleteByUserName(String username);


}
