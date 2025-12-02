package com.example.Java48_RestAPI.controller;

import com.example.Java48_RestAPI.entity.Student;
import com.example.Java48_RestAPI.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentRepository repository;
    public StudentController(StudentRepository repository){
        this.repository=repository;
    }

    @GetMapping
    public List<Student> getAllStudents(){
        return repository.findAll();
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student){
        return repository.save(student);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student ){
        Student existing =repository.findById(id).orElseThrow();
        existing.setName(student.getName());
        existing.setGrade(student.getGrade());

        return repository.save(existing);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id){
        repository.deleteById(id);
    }
}
