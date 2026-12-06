package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Department;

@Repository
@Profile("mysql")
public class DepartmentJpa extends JpaRepo<Department> {
    DepartmentJpa(DepartmentJpaData jpa) {
        super(jpa, Department.class);
    }
}
