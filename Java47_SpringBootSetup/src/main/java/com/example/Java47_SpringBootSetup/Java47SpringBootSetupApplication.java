package com.example.Java47_SpringBootSetup;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Java47SpringBootSetupApplication implements CommandLineRunner {

    @Value("${app.message}")
    private String message;

    public static void main(String[] args) {
        SpringApplication.run(Java47SpringBootSetupApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("====================================");
        System.out.println("  " + message);
        System.out.println("====================================");
    }
}

