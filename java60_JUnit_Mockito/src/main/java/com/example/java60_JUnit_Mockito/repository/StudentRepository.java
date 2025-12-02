package com.example.java60_JUnit_Mockito.repository;

import com.example.java60_JUnit_Mockito.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}

