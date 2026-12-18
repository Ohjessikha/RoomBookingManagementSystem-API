
package com.roombookingmanagementsystem.room.service;

import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.roombookingmanagementsystem.room.dto.RoomRequest;
import com.roombookingmanagementsystem.room.dto.RoomResponse;
import com.roombookingmanagementsystem.room.model.Room;
import com.roombookingmanagementsystem.room.repository.RoomRepository;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public RoomResponse createRoom(RoomRequest request) {

        String roomNumber = request.roomNumber().trim();

        if (roomRepository.existsByRoomNumber(roomNumber)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Room number already exists"
            );
        }

        Room room = new Room(
                roomNumber,
                request.name().trim(),
                request.location().trim(),
                request.capacity(),
                request.description()
        );

        return RoomResponse.from(roomRepository.save(room));
    }

    public List<RoomResponse> getAllActiveRooms() {
        return roomRepository.findByActiveTrue()
                .stream()
                .map(RoomResponse::from)
                .toList();
    }

    public RoomResponse getRoomById(String id) {
        Room room = findRoom(id);
        return RoomResponse.from(room);
    }

    public RoomResponse updateRoom(String id, RoomRequest request) {

        Room room = findRoom(id);

        String roomNumber = request.roomNumber().trim();

        if (roomRepository.existsByRoomNumberAndIdNot(
                roomNumber, id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Room number already exists"
            );
        }

        room.setRoomNumber(roomNumber);
        room.setName(request.name().trim());
        room.setLocation(request.location().trim());
        room.setCapacity(request.capacity());
        room.setDescription(request.description());
        room.setUpdatedAt(Instant.now());

        return RoomResponse.from(roomRepository.save(room));
    }

    public void deactivateRoom(String id) {
        Room room = findRoom(id);
        room.setActive(false);
        room.setUpdatedAt(Instant.now());
        roomRepository.save(room);
    }

    private Room findRoom(String id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Room not found"
                ));
    }
}
