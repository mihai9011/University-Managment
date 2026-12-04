package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.TeachingAssignment;

@Repository
@Profile("mysql")
public class TeachingAssignmentJpa extends JpaRepo<TeachingAssignment> {
    TeachingAssignmentJpa(TeachingAssignmentJpaData jpa) {
        super(jpa, TeachingAssignment.class);
    }
}
