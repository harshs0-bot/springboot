package com.example.Java46_spring_ioc_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootApplication
public class Java46SpringIocDemoApplication implements CommandLineRunner {

    @Autowired
    private Car car;

    public static void main(String[] args) {
        SpringApplication.run(Java46SpringIocDemoApplication.class, args);
    }

    @Override
    public void run(String... args) {
        car.drive();
    }
}
