package com.example.demo;

import org.hibernate.annotations.IdGeneratorType;
import java.lang.annotation.*;

@IdGeneratorType(EmbeddedSequenceGenerator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD})
public @interface EmbeddableSequence {
    String sequenceName() default "STUDENT_ID_SEQ";
    int allocationSize() default 50;
    int initialValue() default 1;
}
