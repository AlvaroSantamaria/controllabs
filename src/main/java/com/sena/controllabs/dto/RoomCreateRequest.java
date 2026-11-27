package com.sena.controllabs.dto;

import com.sena.controllabs.entity.RoomEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record RoomCreateRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
        String name,

        @NotBlank(message = "El bloque es obligatorio")
        @Size(max = 50, message = "El bloque no puede superar los 50 caracteres")
        String locationBlock,

        @NotNull(message = "La capacidad de PCs es obligatoria")
        @PositiveOrZero(message = "La capacidad de PCs debe ser mayor o igual a 0")
        Integer totalPcs
) {
        // Convierte este DTO directamente en una Entidad JPA
        public RoomEntity toEntity() {
                RoomEntity entity = new RoomEntity();
                entity.setNombre(this.name != null ? this.name.trim() : null);
                entity.setBloque(this.locationBlock != null ? this.locationBlock.trim() : null);
                entity.setCapacidadPcs(this.totalPcs);
                entity.setEstado(RoomEntity.RoomStatus.OPERATIVO);
                return entity;
        }
}
