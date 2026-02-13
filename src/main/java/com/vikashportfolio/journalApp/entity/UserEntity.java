package com.vikashportfolio.journalApp.entity;

import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
@Getter
@Setter
public class UserEntity {

    @Id
    private ObjectId id;

    @Indexed(unique = true)
    private String userName;

    private String password;

    @DBRef
    private List<JournalEntry> journalEntries = new ArrayList<>();
    private String role;

    @Override
    public String toString() {
        return "UserEntity{" +
                "id='" + id + '\'' +
                ", userName='" + userName + '\'' +
                '}';
    }

}
