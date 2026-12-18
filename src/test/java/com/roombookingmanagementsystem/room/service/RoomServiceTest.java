
package com.roombookingmanagementsystem.room.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import com.roombookingmanagementsystem.room.dto.RoomRequest;
import com.roombookingmanagementsystem.room.dto.RoomResponse;
import com.roombookingmanagementsystem.room.model.Room;
import com.roombookingmanagementsystem.room.repository.RoomRepository;

class RoomServiceTest {

    private RoomRepository roomRepository;
    private RoomService roomService;

    @BeforeEach
    void setUp() {
        roomRepository = mock(RoomRepository.class);
        roomService = new RoomService(roomRepository);
    }

    @Test
    void createRoomSuccessfully() {

        RoomRequest request = new RoomRequest(
                "A101",
                "Conference Room",
                "Block A, First Floor",
                20,
                "Meeting room"
        );

        when(roomRepository.existsByRoomNumber("A101"))
                .thenReturn(false);

        when(roomRepository.save(any(Room.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        RoomResponse response = roomService.createRoom(request);

        assertEquals("A101", response.roomNumber());
        assertEquals("Conference Room", response.name());
        assertEquals(20, response.capacity());
        assertTrue(response.active());

        verify(roomRepository).save(any(Room.class));
    }

    @Test
    void createRoomWithDuplicateNumberThrowsException() {

        RoomRequest request = new RoomRequest(
                "A101",
                "Conference Room",
                "Block A",
                20,
                "Meeting room"
        );

        when(roomRepository.existsByRoomNumber("A101"))
                .thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> roomService.createRoom(request)
        );

        assertEquals(409, exception.getStatusCode().value());

        verify(roomRepository, never()).save(any(Room.class));
    }

    @Test
    void getAllActiveRoomsSuccessfully() {

        Room room = new Room(
                "A101",
                "Conference Room",
                "Block A",
                20,
                "Meeting room"
        );

        when(roomRepository.findByActiveTrue())
                .thenReturn(List.of(room));

        List<RoomResponse> responses =
                roomService.getAllActiveRooms();

        assertEquals(1, responses.size());
        assertEquals("A101", responses.get(0).roomNumber());
    }

    @Test
    void updateRoomSuccessfully() {

        Room room = new Room(
                "A101",
                "Old Name",
                "Block A",
                10,
                "Old description"
        );

        when(roomRepository.findById("room-id"))
                .thenReturn(Optional.of(room));

        when(roomRepository.existsByRoomNumberAndIdNot("A102", "room-id"))
                .thenReturn(false);

        when(roomRepository.save(any(Room.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        RoomRequest request = new RoomRequest(
                "A102",
                "Updated Room",
                "Block B",
                30,
                "Updated description"
        );

        RoomResponse response =
                roomService.updateRoom("room-id", request);

        assertEquals("A102", response.roomNumber());
        assertEquals("Updated Room", response.name());
        assertEquals(30, response.capacity());

        verify(roomRepository).save(room);
    }

    @Test
    void deactivateRoomSuccessfully() {

        Room room = new Room(
                "A101",
                "Conference Room",
                "Block A",
                20,
                "Meeting room"
        );

        when(roomRepository.findById("room-id"))
                .thenReturn(Optional.of(room));

        when(roomRepository.save(any(Room.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        roomService.deactivateRoom("room-id");

        assertFalse(room.isActive());

        verify(roomRepository).save(room);
    }

    @Test
    void getRoomByIdWhenRoomDoesNotExistThrowsException() {

        when(roomRepository.findById("invalid-id"))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> roomService.getRoomById("invalid-id")
        );

        assertEquals(404, exception.getStatusCode().value());
    }
}
