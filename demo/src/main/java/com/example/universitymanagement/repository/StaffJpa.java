package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Staff;

@Repository
@Profile("mysql")
public class StaffJpa extends JpaRepo<Staff> {
    StaffJpa(StaffJpaData jpa) {
        super(jpa, Staff.class);
    }
}
