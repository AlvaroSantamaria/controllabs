package com.sena.controllabs.dto;

import com.sena.controllabs.entity.EquipmentEntity;

import java.util.UUID;

public record EquipmentResponse(
        UUID id,
        String placaSena,
        String codigoActivo,
        EquipmentEntity.TipoStatus tipo,
        UUID roomId,
        EquipmentEntity.Estado estado
) {
    public static EquipmentResponse fromEntity(EquipmentEntity entity) {
        if (entity == null) {
            return null;
        }
        return new EquipmentResponse(
                entity.getId(),
                entity.getPlacaSena(),
                entity.getCodigoActivo(),
                entity.getTipo(),
                entity.getRoomId(),
                entity.getEstado()
        );
    }
}
