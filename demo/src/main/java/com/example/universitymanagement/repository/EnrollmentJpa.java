package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Enrollment;

@Repository
@Profile("mysql")
public class EnrollmentJpa extends JpaRepo<Enrollment> {
    EnrollmentJpa(EnrollmentJpaData jpa) {
        super(jpa, Enrollment.class);
    }
}
