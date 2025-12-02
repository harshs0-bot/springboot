package com.example.java52_CacheRedis.repository;

import com.example.java52_CacheRedis.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long>{}
