package com.example.Java45_Project.service;

import com.example.Java45_Project.entity.Student;
import com.example.Java45_Project.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student addStudent(Student student) {
        return repo.save(student);
    }

    public Student updateStudent(Long id, Student newStudent) {
        return repo.findById(id)
                .map(student -> {
                    student.setName(newStudent.getName());
                    student.setAge(newStudent.getAge());
                    student.setGrade(newStudent.getGrade());
                    return repo.save(student);
                }).orElse(null);
    }

    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
}
