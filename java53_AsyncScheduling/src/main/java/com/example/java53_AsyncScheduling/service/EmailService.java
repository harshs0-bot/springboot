package com.example.java53_AsyncScheduling.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Async
    public void sendEmail() {
        System.out.println("Sending email started... Thread: " + Thread.currentThread().getName());

        try {
            Thread.sleep(4000); // simulate delay
        } catch (InterruptedException e) {}

        System.out.println("Email sent successfully! Thread: " + Thread.currentThread().getName());
    }
}

