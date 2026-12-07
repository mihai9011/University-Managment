package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Department;

@Repository
@Profile("memory")
public class DepartmentMemory extends InMemoryRepository<Department> {
    DepartmentMemory() {
        super("department.json", Department.class);
    }
}
