package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

// Clean — ID type is StudentId, not Long
public interface StudentRepo extends JpaRepository<Student, StudentId> {
}
