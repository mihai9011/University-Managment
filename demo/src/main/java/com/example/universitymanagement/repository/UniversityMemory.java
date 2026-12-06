package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.University;

@Repository
@Profile("memory")
public class UniversityMemory extends InMemoryRepository<University> {
    UniversityMemory() {
        super("university.json", University.class);
    }
}
