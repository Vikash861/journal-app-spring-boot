package com.vikashportfolio.journalApp.dto.request;

import lombok.Data;

@Data
public class PostRequest {
    private String title;
    private String body;
    private int userId;
}
