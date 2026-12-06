package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Room;

@Repository
@Profile("memory")
public class RoomMemory extends InMemoryRepository<Room> {
    RoomMemory() {
        super("room.json", Room.class);
    }
}
