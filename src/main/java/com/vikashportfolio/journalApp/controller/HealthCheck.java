package com.vikashportfolio.journalApp.controller;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HealthCheck {

    @Value("${user.api.key}")
    private String baseUrl;

    @GetMapping("/health-check")
    public String healthCheck(){
        System.out.println(baseUrl);
        return "Ok";
    }


    @PostConstruct
    public void init() {
        System.out.println(baseUrl); // available
    }



}
