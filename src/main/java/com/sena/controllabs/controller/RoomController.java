package com.sena.controllabs.controller;

import com.sena.controllabs.dto.RoomCreateRequest;
import com.sena.controllabs.dto.RoomResponse;
import com.sena.controllabs.entity.RoomEntity;
import com.sena.controllabs.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    private final RoomService roomService;

    // Solo inyectamos el Servicio, ¡el código queda súper limpio!
    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public ResponseEntity<List<RoomResponse>> getAllRooms() {
        List<RoomResponse> responseList = roomService.findAll()
                .stream()
                .map(RoomResponse::fromEntity) // Conversión directa con referencia a método
                .toList();

        return ResponseEntity.ok(responseList);
    }

    @PostMapping
    public ResponseEntity<RoomResponse> createRoom(@Valid @RequestBody RoomCreateRequest requestDto) {
        // 1. Convertimos DTO -> Entity con .toEntity() y guardamos en el Service
        RoomEntity savedEntity = roomService.save(requestDto.toEntity());

        // 2. Convertimos Entity -> DTO con RoomResponse.fromEntity(...) y respondemos
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(RoomResponse.fromEntity(savedEntity));
    }
}