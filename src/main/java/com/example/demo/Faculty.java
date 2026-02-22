package com.example.demo;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "FACULTY")
public class Faculty implements Serializable {
    @Id
    private Integer id;

    // DDD: cross-aggregate reference by value object ID only (no @ManyToOne / no FK join)
    @Embedded
    @AttributeOverride(name = "id", column = @Column(name = "STUDENT_ID"))
    private StudentId studentId; // plain @Embedded — no @GeneratedValue conflict!

    protected Faculty() {}

    public Faculty(StudentId studentId) {
        this.studentId = studentId;
    }

    public Integer getId() { return id; }

    public void setId(Integer id) {
        this.id = id;
    }

    public StudentId getStudentId() { return studentId; }
    public void setStudentId(StudentId studentId) { this.studentId = studentId; }
}
