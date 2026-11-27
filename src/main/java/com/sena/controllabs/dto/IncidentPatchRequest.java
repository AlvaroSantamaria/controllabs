package com.sena.controllabs.dto;

import com.sena.controllabs.entity.IncidentEntity;

public record IncidentPatchRequest(
        String descripcion,
        IncidentEntity.Prioridad prioridad,
        IncidentEntity.EstadoIncidente estado
) {
    public void applyTo(IncidentEntity entity) {
        if (entity == null) {
            return;
        }
        if (this.descripcion != null && !this.descripcion.isBlank()) {
            entity.setDescripcion(this.descripcion);
        }
        if (this.prioridad != null) {
            entity.setPrioridad(this.prioridad);
        }
        if (this.estado != null) {
            entity.setEstado(this.estado);
        }
    }
}