package com.example.universitymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.universitymanagement.model.Staff;

// spring data generates the sql for this at runtime
public interface StaffJpaData extends JpaRepository<Staff, String> {
}
