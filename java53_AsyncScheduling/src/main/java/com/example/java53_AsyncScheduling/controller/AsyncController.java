package com.example.java53_AsyncScheduling.controller;


import com.example.java53_AsyncScheduling.service.EmailService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AsyncController {

    private final EmailService emailService;

    public AsyncController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping("/send-email")
    public String sendEmail() {
        emailService.sendEmail();
        return "Email request received ✅ (processing in background...)";
    }
}

