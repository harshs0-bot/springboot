package com.example.Java48_RestAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Java48RestApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(Java48RestApiApplication.class, args);
        System.out.println("🚀 REST API running on http://localhost:8080/students");
	}

}
