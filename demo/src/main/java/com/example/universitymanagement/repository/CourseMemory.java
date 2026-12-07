package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Course;

@Repository
@Profile("memory")
public class CourseMemory extends InMemoryRepository<Course> {
    CourseMemory() {
        super("course.json", Course.class);
    }
}
