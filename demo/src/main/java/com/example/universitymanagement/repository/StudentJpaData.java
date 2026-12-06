package com.example.universitymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.universitymanagement.model.Student;

// spring data generates the sql for this at runtime
public interface StudentJpaData extends JpaRepository<Student, String> {
}
