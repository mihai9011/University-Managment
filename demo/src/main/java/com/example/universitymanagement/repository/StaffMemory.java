package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Staff;

@Repository
@Profile("memory")
public class StaffMemory extends InMemoryRepository<Staff> {
    StaffMemory() {
        super("staff.json", Staff.class);
    }
}
