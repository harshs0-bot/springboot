package com.example.java43_spring_data_JPA;


import com.example.java43_spring_data_JPA.Student;
import com.example.java43_spring_data_JPA.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@SpringBootApplication
public class SpringdatajpaDemoApplication implements CommandLineRunner {

    @Autowired
    private StudentRepository repo;

    public static void main(String[] args) {
        SpringApplication.run(SpringdatajpaDemoApplication.class, args);
    }

    @Override
    public void run(String... args) {
        // Insert demo data
        repo.save(new Student("Rohan", 21, "Delhi"));
        repo.save(new Student("Aditi", 23, "Pune"));
        repo.save(new Student("Harsh", 22, "Mumbai"));
        repo.save(new Student("Sara", 24, "Pune"));

        System.out.println("=== All Students ===");
        repo.findAll().forEach(s -> System.out.println(s.getName()));

        System.out.println("\n=== Students in Pune ===");
        repo.findByCity("Pune").forEach(s -> System.out.println(s.getName()));

        System.out.println("\n=== Age > 22 ===");
        repo.findByAgeGreaterThan(22).forEach(s -> System.out.println(s.getName()));

        System.out.println("\n=== Sorted by Name ===");
        repo.findAll(Sort.by("name")).forEach(s -> System.out.println(s.getName()));

        System.out.println("\n=== Paging (2 per page) ===");
        repo.findAll(PageRequest.of(0, 2))
                .forEach(s -> System.out.println(s.getName()));
    }
}

