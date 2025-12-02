package com.example.java53_AsyncScheduling;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class Java53AsyncSchedulingApplication {

	public static void main(String[] args) {
		SpringApplication.run(Java53AsyncSchedulingApplication.class, args);
	}

}
