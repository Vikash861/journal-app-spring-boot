package com.vikashportfolio.journalApp.controller;

import com.vikashportfolio.journalApp.api.response.WheatherResponse;
import com.vikashportfolio.journalApp.dto.response.PostResponse;
import com.vikashportfolio.journalApp.entity.UserEntity;
import com.vikashportfolio.journalApp.service.UserService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.apache.catalina.User;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.security.Key;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;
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

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserEntity user){
        Key key = Keys.hmacShaKeyFor(
                "dummysecretkeydummysecretkeydummysecretkey".getBytes()
        );

        String token = Jwts.builder()

                // 🔹 PAYLOAD (CLAIMS)
                .setSubject(user.getUserName())     // standard claim
                .claim("userId", user.getId())      // custom claim
                .claim("role", "USER")

                // 🔹 META
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + 1000 * 60 * 60)
                )

                // 🔹 SIGNATURE
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();

        return ResponseEntity.ok(token);
    }

    
}

