package com.example.java60_JUnit_Mockito;


import com.example.java60_JUnit_Mockito.entity.Student;
import com.example.java60_JUnit_Mockito.repository.StudentRepository;
import com.example.java60_JUnit_Mockito.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repo;

    @InjectMocks
    private StudentService service;

    @Test
    void testGetStudent() {
        // Arrange
        Student s = new Student(1L, "Harsh", 23);

        when(repo.findById(1L)).thenReturn(Optional.of(s));

        // Act
        Student result = service.getStudent(1L);

        // Assert
        assertEquals("Harsh", result.getName());

        verify(repo, times(1)).findById(1L);
    }
}


