package com.example.java55_ExtendedTodo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "app_user")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true, nullable=false)
    private String username;

    @Column(nullable=false)
    private String password; // BCrypt

    // ROLE_USER or ROLE_ADMIN
    @Column(nullable=false)
    private String role = "ROLE_USER";
}
