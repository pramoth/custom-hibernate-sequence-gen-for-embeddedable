package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class StudentRepoTest {

    @Autowired
    private StudentRepo studentRepo;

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

        // Delete
        studentRepo.delete(updatedStudent);
        assertThat(studentRepo.findById(updatedStudent.getId())).isEmpty();
    }
}
