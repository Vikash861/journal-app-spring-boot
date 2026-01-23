package com.vikashportfolio.journalApp.service;

import com.vikashportfolio.journalApp.api.response.WheatherResponse;
import com.vikashportfolio.journalApp.dto.request.PostRequest;
import com.vikashportfolio.journalApp.dto.response.PostResponse;
import com.vikashportfolio.journalApp.entity.UserEntity;
import com.vikashportfolio.journalApp.repository.UserRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RestTemplate restTemplate;

    // Create user (Register)
    public UserEntity createUser(UserEntity user) {

        if (userRepo.existsByUserName(user.getUserName())) {
            throw new RuntimeException("Username already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");
        return userRepo.save(user);
    }

    // Get user by id
    public Optional<UserEntity> getById(ObjectId id) {
        return userRepo.findById(id);
    }

    // Get user by username
    public Optional<UserEntity> getByUserName(String userName) {
        return userRepo.findByUserName(userName);
    }

    // Get all users
    public List<UserEntity> getAllUsers() {
        return userRepo.findAll();
    }

    // Delete user
    public boolean deleteUser(ObjectId id) {
        if (!userRepo.existsById(id)) {
            return false;
        }
        userRepo.deleteById(id);
        return true;
    }

    public WheatherResponse greet(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        String apiUrl = "https://jsonplaceholder.typicode.com/todos/1";

        ResponseEntity<WheatherResponse> response = restTemplate.exchange(apiUrl, HttpMethod.GET, null, WheatherResponse.class);
        WheatherResponse body = response.getBody();
        return body;

    }

    public PostResponse createPost(){

        String apiUrl = "https://jsonplaceholder.typicode.com";

        PostRequest postRequest = new PostRequest();
        postRequest.setUserId(1);
        postRequest.setTitle("Spring Boot POST");
        postRequest.setBody("Calling external API");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<PostRequest> entity = new HttpEntity<>(postRequest, headers);

        ResponseEntity<PostResponse> response =
                restTemplate.exchange(
                        apiUrl,
                        HttpMethod.POST,
                        entity,
                        PostResponse.class
                );

        PostResponse body = response.getBody();
        return body;

    }

}
