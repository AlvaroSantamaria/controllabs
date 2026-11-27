package com.sena.controllabs.service.impl;

import com.sena.controllabs.dto.IncidentCreateRequest;
import com.sena.controllabs.dto.IncidentPatchRequest;
import com.sena.controllabs.dto.IncidentResponse;
import com.sena.controllabs.entity.IncidentEntity;
import com.sena.controllabs.repository.IncidentRepository;
import com.sena.controllabs.service.IncidentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class IncidentServiceImpl implements IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentServiceImpl(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    @Override
    public List<IncidentResponse> getIncidents(
            UUID equipmentId,
            UUID reportedBy,
            IncidentEntity.Prioridad prioridad,
            IncidentEntity.EstadoIncidente estado
    ) {
        return incidentRepository.findAll()
                .stream()
                .filter(inc -> equipmentId == null || equipmentId.equals(inc.getEquipmentId()))
                .filter(inc -> reportedBy == null || reportedBy.equals(inc.getReportedBy()))
                .filter(inc -> prioridad == null || prioridad == inc.getPrioridad())
                .filter(inc -> estado == null || estado == inc.getEstado())
                .map(IncidentResponse::fromEntity)
                .toList();
    }

    @Override
    public IncidentResponse getIncidentById(Long id) {
        IncidentEntity entity = incidentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Incidente no encontrado con id: " + id));
        return IncidentResponse.fromEntity(entity);
    }

    @Override
    public IncidentResponse createIncident(IncidentCreateRequest request) {
        IncidentEntity saved = incidentRepository.save(request.toEntity());
        return IncidentResponse.fromEntity(saved);
    }

    @Override
    public IncidentResponse patchIncident(Long id, IncidentPatchRequest request) {
        IncidentEntity entity = incidentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Incidente no encontrado con id: " + id));
        request.applyTo(entity);
        IncidentEntity updated = incidentRepository.save(entity);
        return IncidentResponse.fromEntity(updated);
    }

    @Override
    public void deleteById(Long id) {
        incidentRepository.deleteById(id);
    }
}
