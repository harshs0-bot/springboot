package com.example.java43_spring_data_JPA.repository;


import com.example.java43_spring_data_JPA.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // Derived query examples:
    List<Student> findByCity(String city);
    List<Student> findByAgeGreaterThan(int age);
    List<Student> findByNameContaining(String keyword);
}
