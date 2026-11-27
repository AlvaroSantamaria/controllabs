package com.sena.controllabs.service.impl;

import com.sena.controllabs.dto.EquipmentCreateRequest;
import com.sena.controllabs.dto.EquipmentPatchRequest;
import com.sena.controllabs.dto.EquipmentResponse;
import com.sena.controllabs.entity.EquipmentEntity;
import com.sena.controllabs.repository.EquipmentRepository;
import com.sena.controllabs.service.EquipmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EquipmentServiceImpl implements EquipmentService {

    private final EquipmentRepository equipmentRepository;

    public EquipmentServiceImpl(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }

    @Override
    public List<EquipmentResponse> getEquipments(UUID roomId, EquipmentEntity.Estado estado) {
        return equipmentRepository.findAll()
                .stream()
                .filter(eq -> roomId == null || roomId.equals(eq.getRoomId()))
                .filter(eq -> estado == null || estado == eq.getEstado())
                .map(EquipmentResponse::fromEntity)
                .toList();
    }

    @Override
    public EquipmentResponse getEquipmentById(UUID id) {
        EquipmentEntity entity = equipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado con id: " + id));
        return EquipmentResponse.fromEntity(entity);
    }

    @Override
    public EquipmentResponse createEquipment(EquipmentCreateRequest request) {
        EquipmentEntity saved = equipmentRepository.save(request.toEntity());
        return EquipmentResponse.fromEntity(saved);
    }

    @Override
    public EquipmentResponse patchEquipment(UUID id, EquipmentPatchRequest request) {
        EquipmentEntity entity = equipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado con id: " + id));
        request.applyTo(entity);
        EquipmentEntity updated = equipmentRepository.save(entity);
        return EquipmentResponse.fromEntity(updated);
    }

    @Override
    public void deleteById(UUID id) {
        equipmentRepository.deleteById(id);
    }
}
