package com.vikashportfolio.journalApp.repository;

import com.vikashportfolio.journalApp.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepoImp {

    @Autowired
    private MongoTemplate mongoTemplate;

    public UserEntity getUserByUsername(){

        Query q = new Query(Criteria.where("userName").is("Vikash"));
        UserEntity user = mongoTemplate.findOne(q, UserEntity.class);
        return user;

    }



}
