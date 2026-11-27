package com.sena.controllabs.controller;

import com.sena.controllabs.dto.EquipmentCreateRequest;
import com.sena.controllabs.dto.EquipmentPatchRequest;
import com.sena.controllabs.dto.EquipmentResponse;
import com.sena.controllabs.entity.EquipmentEntity;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.UUID;

@RequestMapping("/equipments")
public interface EquipmentControllerApi {

    @GetMapping
    ResponseEntity<List<EquipmentResponse>> getEquipments(
            @RequestParam(required = false) UUID roomId,
            @RequestParam(required = false) EquipmentEntity.Estado estado
    );

    @GetMapping("/{id}")
    ResponseEntity<EquipmentResponse> getEquipmentById(@PathVariable UUID id);

    @PostMapping
    ResponseEntity<EquipmentResponse> createEquipment(@Valid @RequestBody EquipmentCreateRequest request);

    @PatchMapping("/{id}")
    ResponseEntity<EquipmentResponse> patchEquipment(
            @PathVariable UUID id,
            @Valid @RequestBody EquipmentPatchRequest request
    );

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteEquipment(@PathVariable UUID id);
}
