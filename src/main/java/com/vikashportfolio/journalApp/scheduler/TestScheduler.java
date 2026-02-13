package com.vikashportfolio.journalApp.scheduler;


import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

//@Component
public class TestScheduler {

    @Scheduled(cron = "* * * * * ?")
    public void runEverySecond() {
        System.out.println("Running every second");
    }

}
