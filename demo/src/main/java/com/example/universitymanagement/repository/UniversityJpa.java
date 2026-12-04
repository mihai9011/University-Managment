package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.University;

@Repository
@Profile("mysql")
public class UniversityJpa extends JpaRepo<University> {
    UniversityJpa(UniversityJpaData jpa) {
        super(jpa, University.class);
    }
}
