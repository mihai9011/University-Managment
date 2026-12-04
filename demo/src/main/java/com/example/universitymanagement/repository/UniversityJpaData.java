package com.example.universitymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.universitymanagement.model.University;

// spring data generates the sql for this at runtime
public interface UniversityJpaData extends JpaRepository<University, String> {
}
