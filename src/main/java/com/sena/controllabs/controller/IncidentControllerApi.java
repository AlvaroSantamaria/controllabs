package com.sena.controllabs.controller;

import com.sena.controllabs.dto.IncidentCreateRequest;
import com.sena.controllabs.dto.IncidentPatchRequest;
import com.sena.controllabs.dto.IncidentResponse;
import com.sena.controllabs.entity.IncidentEntity;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.UUID;

@RequestMapping("/incidents")
public interface IncidentControllerApi {

    @GetMapping
    ResponseEntity<List<IncidentResponse>> getIncidents(
            @RequestParam(required = false) UUID equipmentId,
            @RequestParam(required = false) UUID reportedBy,
            @RequestParam(required = false) IncidentEntity.Prioridad prioridad,
            @RequestParam(required = false) IncidentEntity.EstadoIncidente estado
    );

    @GetMapping("/{id}")
    ResponseEntity<IncidentResponse> getIncidentById(@PathVariable Long id);

    @PostMapping
    ResponseEntity<IncidentResponse> createIncident(@Valid @RequestBody IncidentCreateRequest request);

    @PatchMapping("/{id}")
    ResponseEntity<IncidentResponse> patchIncident(
            @PathVariable Long id,
            @Valid @RequestBody IncidentPatchRequest request
    );

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteIncident(@PathVariable Long id);
}
