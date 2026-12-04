package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.University;

@Repository
@Profile("file")
public class UniversityFile extends InFileRepository<University> {
    UniversityFile(){
        super("university.json", University.class);
    }
}
