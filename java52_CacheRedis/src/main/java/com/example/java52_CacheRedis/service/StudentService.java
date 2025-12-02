package com.example.java52_CacheRedis.service;

import com.example.java52_CacheRedis.entity.Student;
import com.example.java52_CacheRedis.repository.StudentRepository;
import org.springframework.stereotype.Service;

import org.springframework.cache.annotation.Cacheable;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo){
        this.repo=repo;
    }

    @Cacheable(value = "students",key = "#id")
    public Student getStudentbyId(Long id){
        System.out.println("Fetching from DB...");
        return repo.findById(id).orElse(null);
    }

}
