package com.example.universitymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.universitymanagement.model.Course;

// spring data generates the sql for this at runtime
public interface CourseJpaData extends JpaRepository<Course, String> {
}
