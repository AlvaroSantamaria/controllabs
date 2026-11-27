package com.sena.controllabs.service;

import com.sena.controllabs.dto.IncidentCreateRequest;
import com.sena.controllabs.dto.IncidentPatchRequest;
import com.sena.controllabs.dto.IncidentResponse;
import com.sena.controllabs.entity.IncidentEntity;

import java.util.List;
import java.util.UUID;

public interface IncidentService {

    List<IncidentResponse> getIncidents(
            UUID equipmentId,
            UUID reportedBy,
            IncidentEntity.Prioridad prioridad,
            IncidentEntity.EstadoIncidente estado
    );

    IncidentResponse getIncidentById(Long id);

    IncidentResponse createIncident(IncidentCreateRequest request);

    IncidentResponse patchIncident(Long id, IncidentPatchRequest request);

    void deleteById(Long id);
}
