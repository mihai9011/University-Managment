package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Student;

@Repository
@Profile("memory")
public class StudentMemory extends InMemoryRepository<Student> {
    StudentMemory() {
        super("student.json", Student.class);
    }
}
