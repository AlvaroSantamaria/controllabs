package com.sena.controllabs.dto;

import com.sena.controllabs.entity.RoomEntity;
import java.util.UUID;

public record RoomResponse(
        UUID id,
        String nombre,
        String bloque,
        Integer capacidadPcs,
        String estado
) {
    // Método de fábrica estático: Entity JPA -> DTO Response
    public static RoomResponse fromEntity(RoomEntity entity) {
        if (entity == null) {
            return null;
        }
        String estadoValue = entity.getEstado() != null
                ? entity.getEstado().name()
                : RoomEntity.RoomStatus.OPERATIVO.name();

        return new RoomResponse(
                entity.getId(),
                entity.getNombre(),
                entity.getBloque(),
                entity.getCapacidadPcs(),
                estadoValue
        );
    }
}
