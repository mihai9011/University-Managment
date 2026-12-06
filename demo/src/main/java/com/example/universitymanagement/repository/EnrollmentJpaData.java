package com.example.universitymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.universitymanagement.model.Enrollment;

// spring data generates the sql for this at runtime
public interface EnrollmentJpaData extends JpaRepository<Enrollment, String> {
}
