package com.example.java50_TodoRestAPI.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message="Title cannot be blank")
    @Size(min=3,max=50,message = "Title must be between 3 to 50 chars man !")
    private String title;

    private boolean completed=false;
}
