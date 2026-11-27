package com.sena.controllabs.dto;

import com.sena.controllabs.entity.EquipmentEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record EquipmentCreateRequest(
        @NotBlank(message = "La placa SENA es obligatoria")
        @Size(max = 50, message = "La placa SENA no puede superar los 50 caracteres")
        String placaSena,

        @NotBlank(message = "El código de activo es obligatorio")
        @Size(max = 100, message = "El código de activo no puede superar los 100 caracteres")
        String codigoActivo,

        @NotNull(message = "El tipo de equipo es obligatorio")
        EquipmentEntity.TipoStatus tipo,

        @NotNull(message = "El roomId es obligatorio")
        UUID roomId,

        EquipmentEntity.Estado estado
) {
    public EquipmentEntity toEntity() {
        EquipmentEntity entity = new EquipmentEntity();
        entity.setPlacaSena(this.placaSena);
        entity.setCodigoActivo(this.codigoActivo);
        entity.setTipo(this.tipo);
        entity.setRoomId(this.roomId);
        entity.setEstado(this.estado != null ? this.estado : EquipmentEntity.Estado.OPERATIVO);
        return entity;
    }
}
