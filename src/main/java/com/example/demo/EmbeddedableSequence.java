package com.example.demo;

import org.hibernate.annotations.IdGeneratorType;
import java.lang.annotation.*;

@IdGeneratorType(EmbeddedableSequenceGenerator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD})
public @interface EmbeddedableSequence {
    String sequenceName() default "STUDENT_ID_SEQ";
    int allocationSize() default 50;
    int initialValue() default 1;
}
