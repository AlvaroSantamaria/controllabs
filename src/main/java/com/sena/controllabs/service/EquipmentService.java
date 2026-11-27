package com.sena.controllabs.service;

import com.sena.controllabs.dto.EquipmentCreateRequest;
import com.sena.controllabs.dto.EquipmentPatchRequest;
import com.sena.controllabs.dto.EquipmentResponse;
import com.sena.controllabs.entity.EquipmentEntity;

import java.util.List;
import java.util.UUID;

public interface EquipmentService {

    List<EquipmentResponse> getEquipments(UUID roomId, EquipmentEntity.Estado estado);

    EquipmentResponse getEquipmentById(UUID id);

    EquipmentResponse createEquipment(EquipmentCreateRequest request);

    EquipmentResponse patchEquipment(UUID id, EquipmentPatchRequest request);

    void deleteById(UUID id);
}
