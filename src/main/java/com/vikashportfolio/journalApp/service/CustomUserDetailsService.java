package com.vikashportfolio.journalApp.service;

import com.vikashportfolio.journalApp.entity.UserEntity;
import com.vikashportfolio.journalApp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepo.findByUserName(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User Not Found"));

        return
                User.builder()
                        .username(user.getUserName())
                        .password(user.getPassword())
                        .roles(user.getRole())
                        .build();


    }
}
