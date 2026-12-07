package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Enrollment;

@Repository
@Profile("memory")
public class EnrollmentMemory extends InMemoryRepository<Enrollment> {
    EnrollmentMemory() {
        super("enrollment.json", Enrollment.class);
    }
}
