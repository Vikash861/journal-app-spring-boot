package com.vikashportfolio.journalApp.repository;

import com.vikashportfolio.journalApp.entity.UserEntity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepo extends MongoRepository<UserEntity, ObjectId> {

    Optional<UserEntity> findByUserName(String userName);

    boolean existsByUserName(String userName);
}
