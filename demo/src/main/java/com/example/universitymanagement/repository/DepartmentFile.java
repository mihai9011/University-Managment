package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Department;

@Repository
@Profile("file")
public class DepartmentFile extends InFileRepository<Department> {
    DepartmentFile(){
        super("department.json", Department.class);
    }
}
