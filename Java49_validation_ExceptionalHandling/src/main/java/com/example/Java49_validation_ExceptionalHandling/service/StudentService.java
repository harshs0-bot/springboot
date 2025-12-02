package com.example.Java49_validation_ExceptionalHandling.service;

import com.example.Java49_validation_ExceptionalHandling.entity.Student;
import com.example.Java49_validation_ExceptionalHandling.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    public final StudentRepository repository;

    public StudentService(StudentRepository repository){
        this.repository=repository;
    }

    public List<Student> getAllStudents(){
        return repository.findAll();
    }

    public Student addStudent(Student student){
        return repository.save(student);
    }

    public Student updateStudent(Long id,Student student){
        Student existing=repository.findById(id)
                .orElseThrow(()->new RuntimeException("Student not found with id: "+id));
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setAge(student.getAge());
        return repository.save(existing);

    }

    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

}
