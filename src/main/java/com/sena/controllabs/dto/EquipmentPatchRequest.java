package com.sena.controllabs.dto;

import com.sena.controllabs.entity.EquipmentEntity;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record EquipmentPatchRequest(
        @Size(max = 50, message = "La placa SENA no puede superar los 50 caracteres")
        String placaSena,

        @Size(max = 100, message = "El código de activo no puede superar los 100 caracteres")
        String codigoActivo,

        EquipmentEntity.TipoStatus tipo,

        UUID roomId,

        EquipmentEntity.Estado estado
) {
    public void applyTo(EquipmentEntity entity) {
        if (entity == null) {
            return;
        }
        if (this.placaSena != null && !this.placaSena.isBlank()) {
            entity.setPlacaSena(this.placaSena);
        }
        if (this.codigoActivo != null && !this.codigoActivo.isBlank()) {
            entity.setCodigoActivo(this.codigoActivo);
        }
        if (this.tipo != null) {
            entity.setTipo(this.tipo);
        }
        if (this.roomId != null) {
            entity.setRoomId(this.roomId);
        }
        if (this.estado != null) {
            entity.setEstado(this.estado);
        }
    }
}
