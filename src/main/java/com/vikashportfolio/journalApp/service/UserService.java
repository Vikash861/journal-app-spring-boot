package com.vikashportfolio.journalApp.service;

import com.vikashportfolio.journalApp.entity.UserEntity;
import com.vikashportfolio.journalApp.repository.UserRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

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
}
