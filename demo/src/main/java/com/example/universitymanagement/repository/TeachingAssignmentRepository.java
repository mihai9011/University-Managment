package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.TeachingAssignment;

@Repository
@Profile("file")
public class TeachingAssignmentRepository extends InFileRepository<TeachingAssignment>{
    TeachingAssignmentRepository(){
        super("teachingassignment.json", TeachingAssignment.class);
    };
}   
