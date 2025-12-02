package com.example.java55_ExtendedTodo.repository;

import com.example.java55_ExtendedTodo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UserRepository extends JpaRepository<User,Long>{
    Optional<User>findByUsername(String username);
    boolean existsByUsername(String username);
}
