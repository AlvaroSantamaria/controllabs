package com.sena.controllabs.dto;

import com.sena.controllabs.entity.IncidentEntity;

import java.time.OffsetDateTime;
import java.util.UUID;

public record IncidentResponse(
        Long id,
        UUID equipmentId,
        UUID reportedBy,
        String descripcion,
        IncidentEntity.Prioridad prioridad,
        IncidentEntity.EstadoIncidente estado,
        OffsetDateTime createdAt
) {
    public static IncidentResponse fromEntity(IncidentEntity entity) {
        if (entity == null) {
            return null;
        }
        return new IncidentResponse(
                entity.getId(),
                entity.getEquipmentId(),
                entity.getReportedBy(),
                entity.getDescripcion(),
                entity.getPrioridad(),
                entity.getEstado(),
                entity.getCreatedAt()
        );
    }
}
