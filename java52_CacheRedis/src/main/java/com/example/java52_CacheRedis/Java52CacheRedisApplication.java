package com.example.java52_CacheRedis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class Java52CacheRedisApplication {

    public static void main(String[] args) {
        SpringApplication.run(Java52CacheRedisApplication.class, args);
    }
}
