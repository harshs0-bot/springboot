package com.example.Java45_Project.repository;

import com.example.Java45_Project.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
