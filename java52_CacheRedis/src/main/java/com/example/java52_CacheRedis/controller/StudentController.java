package com.example.java52_CacheRedis.controller;

import com.example.java52_CacheRedis.entity.Student;
import com.example.java52_CacheRedis.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {
    private StudentService service;

    public StudentController(StudentService service){
        this.service=service;
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id){
        return service.getStudentbyId(id);
    }

}
