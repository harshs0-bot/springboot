package com.project.tcs;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.project.tcs.Student;
import com.project.tcs.repository.StudentRepository;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner run(StudentRepository repo) {
        return args -> {
            repo.save(new Student("Harsh"));
            System.out.println("✅ Student saved successfully!");
            repo.findAll().forEach(s -> System.out.println("Student: " + s.getName()));
        };
    }
}

