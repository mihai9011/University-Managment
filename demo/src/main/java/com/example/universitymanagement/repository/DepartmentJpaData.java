package com.example.universitymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.universitymanagement.model.Department;

// spring data generates the sql for this at runtime
public interface DepartmentJpaData extends JpaRepository<Department, String> {
}
