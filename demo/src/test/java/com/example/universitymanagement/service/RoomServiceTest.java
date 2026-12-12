package com.example.universitymanagement.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.universitymanagement.model.Room;
import com.example.universitymanagement.model.University;
import com.example.universitymanagement.repository.Repo;

@ExtendWith(MockitoExtension.class)
class RoomServiceTest {

    @Mock private Repo<Room> roomRepo;
    @Mock private Repo<University> universityRepo;

    private final Room roomB = new Room(30, "B202", "university-2");
    private final Room roomC = new Room(40, "C303", "university-3");
    private final Room roomA = new Room(10, "A101", "university-1");

    private RoomService roomService;

    @BeforeEach
    void setUp() {
        roomService = new RoomService(roomRepo, universityRepo);
        when(roomRepo.findAll()).thenReturn(List.of(roomB, roomC, roomA));
    }

    @Test
    void filtersRoomNumbersWithoutCaseSensitivityOrSurroundingWhitespace() {
        assertEquals(List.of("B202"), roomService.getAll(" b ", "", "number", "asc").stream()
                .map(Room::getNumber)
                .toList());
    }

    @Test
    void filtersByUniversityAndCombinesBothCriteria() {
        assertEquals(List.of("B202"), roomService.getAll("", "university-2", "number", "asc").stream()
                .map(Room::getNumber)
                .toList());
        assertEquals(List.of("B202"), roomService.getAll("b", "university-2", "number", "asc").stream()
                .map(Room::getNumber)
                .toList());
    }

    @Test
    void sortsByNumberInBothDirections() {
        assertEquals(List.of("A101", "B202", "C303"), roomService.getAll(null, null, " NUMBER ", "asc").stream()
                .map(Room::getNumber)
                .toList());
        assertEquals(List.of("C303", "B202", "A101"), roomService.getAll(null, null, "number", " DESC ").stream()
                .map(Room::getNumber)
                .toList());
    }

    @Test
    void sortsByCapacityAndUniversityId() {
        assertEquals(List.of("A101", "B202", "C303"), roomService.getAll(null, null, "capacity", "asc").stream()
                .map(Room::getNumber)
                .toList());
        assertEquals(List.of("A101", "B202", "C303"), roomService.getAll(null, null, "universityId", "asc").stream()
                .map(Room::getNumber)
                .toList());
    }

    @Test
    void blankOrUnknownOptionsDefaultToNumberAscending() {
        assertEquals(List.of("A101", "B202", "C303"), roomService.getAll(" ", null, "unknown", null).stream()
                .map(Room::getNumber)
                .toList());
    }
}