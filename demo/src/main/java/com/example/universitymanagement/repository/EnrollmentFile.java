package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Enrollment;

@Repository
@Profile("file")
public class EnrollmentFile extends InFileRepository<Enrollment>{
    EnrollmentFile(){
        super("enrollment.json", Enrollment.class);
    };
}
