package com.example.java55_ExtendedTodo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableCaching
@EnableAsync
@SpringBootApplication
public class Java55ExtendedTodoApplication {

	public static void main(String[] args) {
		SpringApplication.run(Java55ExtendedTodoApplication.class, args);
	}

}
