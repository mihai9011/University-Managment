package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Course;

@Repository
@Profile("mysql")
public class CourseJpa extends JpaRepo<Course> {
    CourseJpa(CourseJpaData jpa) {
        super(jpa, Course.class);
    }
}
