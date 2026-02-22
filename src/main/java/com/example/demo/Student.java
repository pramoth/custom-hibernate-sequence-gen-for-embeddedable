package com.example.demo;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "STUDENT")
public class Student implements Serializable {

    @EmbeddedId
    private StudentId id = new StudentId(); // must be initialized so Hibernate can inject generated value

    private String name;

    protected Student() {} // JPA only

    public Student(String name) {
        this.name = name;
    }

    public StudentId getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
