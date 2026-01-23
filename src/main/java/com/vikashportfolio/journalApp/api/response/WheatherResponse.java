package com.vikashportfolio.journalApp.api.response;

import lombok.Data;

@Data
public class WheatherResponse {
    private int userId;
    private int id;
    private String title;
    private boolean completed;
}
