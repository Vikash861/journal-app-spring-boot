package com.vikashportfolio.journalApp.service;

import com.vikashportfolio.journalApp.repository.UserRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataMongoTest
public class UserServiceTests {

    @Autowired
    private UserRepo userRepo;

    @ParameterizedTest
    @ValueSource(strings = {"Vikash", "Admin", "fdggd"})
    public void testFindByUserName(String username){
//        assertEquals(4, 2+2);
        assertNotNull(userRepo.findByUserName(username), "user not with name" + username);
    }

    @Test
    public void addTwo(){
        int sum = 3-1;
        assertEquals(4,sum);
    }







}
