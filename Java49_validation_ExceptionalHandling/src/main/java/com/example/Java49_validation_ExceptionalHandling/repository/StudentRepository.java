package com.example.Java49_validation_ExceptionalHandling.repository;

import com.example.Java49_validation_ExceptionalHandling.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long>{}
