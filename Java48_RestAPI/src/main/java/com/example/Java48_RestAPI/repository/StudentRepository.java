package com.example.Java48_RestAPI.repository;

import com.example.Java48_RestAPI.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long>{}
