package com.sena.controllabs.controller;

import com.sena.controllabs.dto.EquipmentCreateRequest;
import com.sena.controllabs.dto.EquipmentPatchRequest;
import com.sena.controllabs.dto.EquipmentResponse;
import com.sena.controllabs.entity.EquipmentEntity;
import com.sena.controllabs.service.EquipmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
public class EquipmentController implements EquipmentControllerApi {

    private final EquipmentService equipmentService;

    public EquipmentController(EquipmentService equipmentService) {
        this.equipmentService = equipmentService;
    }

    @Override
    public ResponseEntity<List<EquipmentResponse>> getEquipments(UUID roomId, EquipmentEntity.Estado estado) {
        return ResponseEntity.ok(equipmentService.getEquipments(roomId, estado));
    }

    @Override
    public ResponseEntity<EquipmentResponse> getEquipmentById(UUID id) {
        return ResponseEntity.ok(equipmentService.getEquipmentById(id));
    }

    @Override
    public ResponseEntity<EquipmentResponse> createEquipment(EquipmentCreateRequest request) {
        EquipmentResponse created = equipmentService.createEquipment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Override
    public ResponseEntity<EquipmentResponse> patchEquipment(UUID id, EquipmentPatchRequest request) {
        return ResponseEntity.ok(equipmentService.patchEquipment(id, request));
    }

    @Override
    public ResponseEntity<Void> deleteEquipment(UUID id) {
        equipmentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}