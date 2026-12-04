package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Student;

@Repository
@Profile("file")
public class StudentRepository extends InFileRepository<Student>{
    StudentRepository(){
        super("student.json", Student.class);
    };
}
