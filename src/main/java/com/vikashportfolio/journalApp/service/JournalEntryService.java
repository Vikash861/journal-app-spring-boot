package com.vikashportfolio.journalApp.service;

import com.vikashportfolio.journalApp.entity.JournalEntry;
import com.vikashportfolio.journalApp.entity.UserEntity;
import com.vikashportfolio.journalApp.repository.JournalEntryRepo;
import com.vikashportfolio.journalApp.repository.UserRepo;
import lombok.extern.slf4j.Slf4j;
import lombok.extern.slf4j.XSlf4j;
import org.apache.catalina.User;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class JournalEntryService {
    @Autowired
    private JournalEntryRepo journalEntryRepo;
    @Autowired
    private UserRepo userRepo;

//    private final static Logger logger = LoggerFactory.getLogger(JournalEntryService.class);

//    @Transactional
    public void saveEntry(JournalEntry entry, String userName){

        entry.setCreatedAt(LocalDateTime.now());
        JournalEntry savedJournalEntry = journalEntryRepo.save(entry);

        Optional<UserEntity> optionalUser = userRepo.findByUserName(userName);

        if (!optionalUser.isPresent()) {
            throw new RuntimeException("User not found");
        }

        UserEntity user = optionalUser.get();

        if (user.getJournalEntries() == null) {
            user.setJournalEntries(new ArrayList<JournalEntry>());
        }

        user.getJournalEntries().add(savedJournalEntry);

        log.info("user saved successfully");
        userRepo.save(user);
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepo.findAll();
    }

    public Optional<JournalEntry> get(ObjectId id) {
        return journalEntryRepo.findById(id);
    }

    public boolean delete(ObjectId id) {

        if (!journalEntryRepo.existsById(id)) {
            return false;
        }

        journalEntryRepo.deleteById(id);
        return true;
    }

}
