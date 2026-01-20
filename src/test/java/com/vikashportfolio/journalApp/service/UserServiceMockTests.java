package com.vikashportfolio.journalApp.service;

import com.vikashportfolio.journalApp.entity.UserEntity;
import com.vikashportfolio.journalApp.repository.UserRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.verification.VerificationMode;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceMockTests {

    @Mock
    private UserRepo userRepo;

    @Mock
    private PasswordEncoder passwordEncoder;


    @InjectMocks
    private UserService userService;

    @Test
    void testCreateUser(){
        UserEntity userEntity = new UserEntity();
        userEntity.setUserName("Ramesh");

        when(userRepo.save(any(UserEntity.class)))
                .thenReturn(userEntity);


        UserEntity user = new UserEntity();
        user.setUserName("Vikash");
        UserEntity result = userService.createUser(user);

        assertNotNull(result);
        verify(userRepo, times(2)).save(any(UserEntity.class));

    }



}
