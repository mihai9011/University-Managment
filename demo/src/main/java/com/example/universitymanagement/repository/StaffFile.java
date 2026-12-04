package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Staff;

@Repository
@Profile("file")
public class StaffFile extends InFileRepository<Staff>{
    StaffFile(){
        super("staff.json", Staff.class);
    };
}
