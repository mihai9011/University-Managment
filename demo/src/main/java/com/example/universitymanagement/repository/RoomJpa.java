package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Room;

@Repository
@Profile("mysql")
public class RoomJpa extends JpaRepo<Room> {
    RoomJpa(RoomJpaData jpa) {
        super(jpa, Room.class);
    }
}
