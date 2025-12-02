package com.example.java60_JUnit_Mockito.service;

import com.example.java60_JUnit_Mockito.entity.Student;
import com.example.java60_JUnit_Mockito.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student getStudent(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Student saveStudent(Student student) {
        return repo.save(student);
    }
}


