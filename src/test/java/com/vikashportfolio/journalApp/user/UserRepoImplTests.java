package com.vikashportfolio.journalApp.user;

import com.vikashportfolio.journalApp.entity.UserEntity;
import com.vikashportfolio.journalApp.repository.UserRepoImp;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserRepoImplTests {

    @Autowired
    private UserRepoImp userRepoImp;

    @Test
    public void getUserByUsernameTest(){
        UserEntity userByUsername = userRepoImp.getUserByUsername();
        System.out.println(userByUsername);
    }

}
