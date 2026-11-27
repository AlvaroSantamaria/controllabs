package com.sena.controllabs.controller;

import com.sena.controllabs.dto.IncidentCreateRequest;
import com.sena.controllabs.dto.IncidentPatchRequest;
import com.sena.controllabs.dto.IncidentResponse;
import com.sena.controllabs.entity.IncidentEntity;
import com.sena.controllabs.service.IncidentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
public class IncidentController implements IncidentControllerApi {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @Override
    public ResponseEntity<List<IncidentResponse>> getIncidents(
            UUID equipmentId,
            UUID reportedBy,
            IncidentEntity.Prioridad prioridad,
            IncidentEntity.EstadoIncidente estado
    ) {
        return ResponseEntity.ok(incidentService.getIncidents(equipmentId, reportedBy, prioridad, estado));
    }

    @Override
    public ResponseEntity<IncidentResponse> getIncidentById(Long id) {
        return ResponseEntity.ok(incidentService.getIncidentById(id));
    }

    @Override
    public ResponseEntity<IncidentResponse> createIncident(IncidentCreateRequest request) {
        IncidentResponse created = incidentService.createIncident(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Override
    public ResponseEntity<IncidentResponse> patchIncident(Long id, IncidentPatchRequest request) {
        return ResponseEntity.ok(incidentService.patchIncident(id, request));
    }

    @Override
    public ResponseEntity<Void> deleteIncident(Long id) {
        incidentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}