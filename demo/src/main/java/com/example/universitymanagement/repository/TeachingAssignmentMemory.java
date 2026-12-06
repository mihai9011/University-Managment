package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.TeachingAssignment;

@Repository
@Profile("memory")
public class TeachingAssignmentMemory extends InMemoryRepository<TeachingAssignment> {
    TeachingAssignmentMemory() {
        super("teachingassignment.json", TeachingAssignment.class);
    }
}
