package com.sena.controllabs.controller;

import com.sena.controllabs.dto.RoomCreateRequest;
import com.sena.controllabs.dto.RoomPatchRequest;
import com.sena.controllabs.dto.RoomResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/rooms")
public interface RoomControllerApi {

    @GetMapping
    ResponseEntity<List<RoomResponse>> getAllRooms();

    @PostMapping
    ResponseEntity<RoomResponse> createRoom(@Valid @RequestBody RoomCreateRequest request);

    @GetMapping("/{id}")
    ResponseEntity<RoomResponse> getRoomById(@PathVariable UUID id);

    @PatchMapping("/{id}")
    ResponseEntity<RoomResponse> patchRoom(@PathVariable UUID id, @Valid @RequestBody RoomPatchRequest request);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteRoom(@PathVariable UUID id);
}
