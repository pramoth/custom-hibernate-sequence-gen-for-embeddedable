package com.example.demo;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

import java.io.Serializable;

@Entity
public class Book {
    @Embeddable
    public static record BookId(    @EmbeddedableSequence(sequenceName = "BOOK_ID_SEQ", allocationSize = 50,initialValue = 500) Integer id) implements Serializable{}

    @EmbeddedId
    private BookId bookId;
}
