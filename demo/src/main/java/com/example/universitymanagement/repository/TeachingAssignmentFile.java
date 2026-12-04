package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.TeachingAssignment;

@Repository
@Profile("file")
public class TeachingAssignmentFile extends InFileRepository<TeachingAssignment>{
    TeachingAssignmentFile(){
        super("teachingassignment.json", TeachingAssignment.class);
    };
}   
