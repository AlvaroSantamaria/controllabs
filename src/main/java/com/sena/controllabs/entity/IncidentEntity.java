package com.sena.controllabs.entity;

import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "incidents")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class IncidentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El equipo es obligatorio")
    @Column(name = "equipment_id", nullable = false)
    private UUID equipmentId;

    @NotNull(message = "El usuario que reporta es obligatorio")
    @Column(name = "reported_by", nullable = false)
    private UUID reportedBy;

    @NotBlank(message = "La descripción es obligatoria")
    @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @NotNull(message = "La prioridad es obligatoria")
    @Enumerated(EnumType.STRING)
    @Column(name = "prioridad", nullable = false, length = 10)
    private Prioridad prioridad;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 16)
    private EstadoIncidente estado = EstadoIncidente.PENDIENTE;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @PrePersist
    private void aplicarValoresPorDefecto() {
        if (this.estado == null) {
            this.estado = EstadoIncidente.PENDIENTE;
        }
        if (this.createdAt == null) {
            this.createdAt = OffsetDateTime.now();
        }
    }

    public enum Prioridad {
        BAJA,
        MEDIA,
        ALTA
    }

    public enum EstadoIncidente {
        PENDIENTE,
        EN_PROCESO,
        RESUELTA
    }
}
