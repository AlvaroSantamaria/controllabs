package com.sena.controllabs.dto;

import com.sena.controllabs.entity.RoomEntity;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record RoomPatchRequest(
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
        String nombre,

        @Size(max = 50, message = "El bloque no puede superar los 50 caracteres")
        String bloque,

        @PositiveOrZero(message = "La capacidad de PCs debe ser mayor o igual a 0")
        Integer capacidadPcs,

        @Pattern(
                regexp = "^(OPERATIVO|MANTENIMIENTO|INACTIVO)$",
                message = "El estado debe ser OPERATIVO, MANTENIMIENTO o INACTIVO"
        )
        String estado
) {
    // Aplica solo los campos no nulos sobre una RoomEntity existente
    public void applyToEntity(RoomEntity entity) {
        if (this.nombre != null && !this.nombre.isBlank()) {
            entity.setNombre(this.nombre.trim());
        }
        if (this.bloque != null && !this.bloque.isBlank()) {
            entity.setBloque(this.bloque.trim());
        }
        if (this.capacidadPcs != null) {
            entity.setCapacidadPcs(this.capacidadPcs);
        }
        if (this.estado != null && !this.estado.isBlank()) {
            entity.setEstado(RoomEntity.RoomStatus.valueOf(this.estado.trim().toUpperCase()));
        }
    }
}
