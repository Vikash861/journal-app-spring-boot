package com.vikashportfolio.journalApp.controller;

import com.vikashportfolio.journalApp.entity.JournalEntry;
import com.vikashportfolio.journalApp.entity.UserEntity;
import com.vikashportfolio.journalApp.repository.UserRepo;
import com.vikashportfolio.journalApp.service.JournalEntryService;
import org.apache.catalina.User;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {

//    private Map<Long, JournalEntry> journalEntries = new HashMap<>();
    @Autowired
    private JournalEntryService journalEntryService;
    @Autowired
    private  UserRepo userRepo;

    @GetMapping("/user")
    public ResponseEntity<List<JournalEntry>> getAll() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        UserEntity user = userRepo.findByUserName(userName)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(user.getJournalEntries());
    }


    @PostMapping("/user")
    public ResponseEntity<?> createEntry(
            @RequestBody JournalEntry entry
    ) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        journalEntryService.saveEntry(entry, userName);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Optional<JournalEntry>> getJournalEntryById(@PathVariable ObjectId id){
        Optional<JournalEntry> journalEntry = journalEntryService.get(id);
        if (journalEntry.isPresent()){
            return new ResponseEntity<>(journalEntry, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteJournalEntryById(@PathVariable ObjectId id){
        if(journalEntryService.delete(id)){
            return new ResponseEntity<>(HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

//    @PutMapping("/{id}")
//    public String updateJournalEntryById(@PathVariable ObjectId id, @RequestBody JournalEntry entry){
//        JournalEntry old = journalEntryService.get(id).orElse(null);
//        if(old != null){
//            old.setTitle(entry.getTitle() != null && entry.getTitle() != "" ? entry.getTitle() : old.getTitle());
//            old.setContent(entry.getContent() != null && entry.getContent() != "" ? entry.getContent() : old.getContent());
//        }
//
//        journalEntryService.saveEntry(old);
//
//        return "Entry Update Successfully";
//
//
//
//    }


}
