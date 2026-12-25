package com.ed.journal_entry.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import com.ed.journal_entry.entity.UserEntity;

import java.util.*;
public class UserServiceImp {
    
    
    @Autowired
    private MongoTemplate mongoTemplate;

    private List<UserEntity> getUserForSentimentAnalysis(){
        Query query = new Query();
        // query.addCriteria(Criteria.where("name").is("yuvraj"));

        query.addCriteria(Criteria.where("name").is("yuvraj").and("age").is(26));
        List<UserEntity> user =  mongoTemplate.find(query, UserEntity.class);
        return user;
    }
}
