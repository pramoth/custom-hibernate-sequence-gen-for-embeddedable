package com.example.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class StudentId implements Serializable {

    @EmbeddedableSequence(sequenceName = "STUDENT_ID_SEQ", allocationSize = 50)
    @Column(name = "ID")
    private Long id;

    protected StudentId() {}

    public StudentId(Long id) {
        this.id = id;
    }

    public Long getValue() { return id; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof StudentId)) return false;
        return Objects.equals(id, ((StudentId) o).id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() { return "StudentId(" + id + ")"; }
}
