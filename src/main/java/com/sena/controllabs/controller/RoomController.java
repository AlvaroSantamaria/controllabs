package com.sena.controllabs.controller;

import com.sena.controllabs.dto.RoomCreateRequest;
import com.sena.controllabs.dto.RoomPatchRequest;
import com.sena.controllabs.dto.RoomResponse;
import com.sena.controllabs.entity.RoomEntity;
import com.sena.controllabs.service.RoomService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
public class RoomController implements RoomControllerApi {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @Override
    public ResponseEntity<List<RoomResponse>> getAllRooms() {
        List<RoomResponse> rooms = roomService.findAll().stream()
                .map(RoomResponse::fromEntity)
                .toList();
        return ResponseEntity.ok(rooms);
    }

    @Override
    public ResponseEntity<RoomResponse> createRoom(RoomCreateRequest request) {
        RoomEntity created = roomService.save(request.toEntity());
        return ResponseEntity.status(HttpStatus.CREATED).body(RoomResponse.fromEntity(created));
    }

    @Override
    public ResponseEntity<RoomResponse> getRoomById(UUID id) {
        return roomService.findById(id)
                .map(room -> ResponseEntity.ok(RoomResponse.fromEntity(room)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<RoomResponse> patchRoom(UUID id, RoomPatchRequest request) {
        return roomService.findById(id)
                .map(existing -> {
                    request.applyToEntity(existing);
                    RoomEntity updated = roomService.save(existing);
                    return ResponseEntity.ok(RoomResponse.fromEntity(updated));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<Void> deleteRoom(UUID id) {
        roomService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}