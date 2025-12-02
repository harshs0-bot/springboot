package com.example.java60_JUnit_Mockito;

import com.example.java60_JUnit_Mockito.controller.StudentController;
import com.example.java60_JUnit_Mockito.entity.Student;
import com.example.java60_JUnit_Mockito.service.StudentService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService service;

    @Test
    void testGetStudentAPI() throws Exception {

        // Mocking student returned by the service
        Student s = new Student(1L, "Harsh", 23);

        when(service.getStudent(1L)).thenReturn(s);

        // Performing GET request and verifying
        mockMvc.perform(get("/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Harsh"))
                .andExpect(jsonPath("$.age").value(23));
    }
}
