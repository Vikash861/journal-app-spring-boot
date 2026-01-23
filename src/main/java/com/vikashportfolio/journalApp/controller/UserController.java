package com.vikashportfolio.journalApp.controller;

import com.vikashportfolio.journalApp.api.response.WheatherResponse;
import com.vikashportfolio.journalApp.dto.response.PostResponse;
import com.vikashportfolio.journalApp.entity.UserEntity;
import com.vikashportfolio.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Create user
    @PostMapping
    public ResponseEntity<UserEntity> create(@RequestBody UserEntity user) {
        UserEntity savedUser = userService.createUser(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // Get user by id
    @GetMapping("/{id}")
    public ResponseEntity<UserEntity> get(@PathVariable String userName) {

        UserEntity user = userService.getByUserName(userName).orElse(null);

        if (user == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(user, HttpStatus.OK);
    }
    
//    @GetMapping
//    public ResponseEntity<List<UserEntity>> get(){
//        List<UserEntity> allUsers = userService.getAllUsers();
//        return new ResponseEntity<>(allUsers, HttpStatus.OK);
//    }

    @GetMapping("/greet")
    public ResponseEntity<WheatherResponse> greet() {
        WheatherResponse response = userService.greet();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/post")
    public  ResponseEntity<PostResponse> post(){
        PostResponse res = userService.createPost();
        return ResponseEntity.ok(res);
    }

    
}

