package com.example.java50_TodoRestAPI.repository;

import com.example.java50_TodoRestAPI.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TodoRepository extends JpaRepository<Todo,Long> {}
