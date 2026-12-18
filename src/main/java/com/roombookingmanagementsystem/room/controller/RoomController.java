
package com.roombookingmanagementsystem.room.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.roombookingmanagementsystem.room.dto.RoomResponse;
import com.roombookingmanagementsystem.room.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public List<RoomResponse> getAllActiveRooms() {
        return roomService.getAllActiveRooms();
    }

    @GetMapping("/{id}")
    public RoomResponse getRoomById(@PathVariable String id) {
        return roomService.getRoomById(id);
    }
}
