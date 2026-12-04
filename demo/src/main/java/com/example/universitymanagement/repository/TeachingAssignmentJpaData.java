package com.example.universitymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.universitymanagement.model.TeachingAssignment;

// spring data generates the sql for this at runtime
public interface TeachingAssignmentJpaData extends JpaRepository<TeachingAssignment, String> {
}
