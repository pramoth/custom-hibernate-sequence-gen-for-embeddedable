package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class StudentRepoTest {
    @Autowired
    private StudentRepo studentRepo;
    @Autowired FacultyRepo facultyRepo;
    @Autowired BookRepo bookRepo;

    @Rollback(false)
    @Test
    void testStudentCRUD() {
        // Create
        Student student = new Student();
        student.setName("Test Student");
        
        // We assume the ID is generated automatically due to @GeneratedValue annotation in Student class
        Student savedStudent = studentRepo.save(student);
        
        assertThat(savedStudent).isNotNull();
        assertThat(savedStudent.getId()).isNotNull();
        assertThat(savedStudent.getName()).isEqualTo("Test Student");

        // Read
        Student foundStudent = studentRepo.findById(savedStudent.getId()).orElse(null);
        assertThat(foundStudent).isNotNull();
        assertThat(foundStudent.getName()).isEqualTo("Test Student");

        // Update
        foundStudent.setName("Updated Student");
        Student updatedStudent = studentRepo.save(foundStudent);
        assertThat(updatedStudent.getName()).isEqualTo("Updated Student");


        Faculty faculty = new Faculty();
        faculty.setId(1);
        faculty.setStudentId(savedStudent.getId());
        facultyRepo.save(faculty);

        Book book = new Book();
        bookRepo.save(book);
    }
}
