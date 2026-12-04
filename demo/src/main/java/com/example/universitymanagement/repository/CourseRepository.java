package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Course;

@Repository
@Profile("file")
public class CourseRepository extends InFileRepository<Course> {
    CourseRepository(){
        super("course.json", Course.class);
    }
}
