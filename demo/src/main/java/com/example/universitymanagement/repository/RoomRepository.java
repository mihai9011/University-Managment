package com.example.universitymanagement.repository;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.universitymanagement.model.Room;

@Repository
@Profile("file")
public class RoomRepository extends InFileRepository<Room> {
    RoomRepository(){
        super("room.json", Room.class);
    }
}
