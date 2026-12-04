package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Student;

@Repository
@Profile("mysql")
public class StudentJpa extends JpaRepo<Student> {
    StudentJpa(StudentJpaData jpa) {
        super(jpa, Student.class);
    }
}
