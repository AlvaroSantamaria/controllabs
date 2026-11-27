package com.sena.controllabs.dto;

import com.sena.controllabs.entity.IncidentEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;
import java.util.UUID;

public record IncidentCreateRequest(
        @NotNull(message = "El equipo es obligatorio")
        UUID equipmentId,

        @NotNull(message = "El usuario que reporta es obligatorio")
        UUID reportedBy,

        @NotBlank(message = "La descripción es obligatoria")
        String descripcion,

        @NotNull(message = "La prioridad es obligatoria")
        IncidentEntity.Prioridad prioridad,

        IncidentEntity.EstadoIncidente estado
) {
    public IncidentEntity toEntity() {
        IncidentEntity entity = new IncidentEntity();
        entity.setEquipmentId(this.equipmentId);
        entity.setReportedBy(this.reportedBy);
        entity.setDescripcion(this.descripcion);
        entity.setPrioridad(this.prioridad);
        entity.setEstado(this.estado != null ? this.estado : IncidentEntity.EstadoIncidente.PENDIENTE);
        entity.setCreatedAt(OffsetDateTime.now());
        return entity;
    }
}