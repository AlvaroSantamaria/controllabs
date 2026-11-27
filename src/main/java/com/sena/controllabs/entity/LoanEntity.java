package com.sena.controllabs.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "loans")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class LoanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private RoomEntity room;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "instructor_id", nullable = false)
    private UserEntity instructor;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "guarda_id", nullable = false)
    private UserEntity guarda;

    @NotNull(message = "El número de PC es obligatorio")
    @Positive(message = "El número de PC debe ser mayor que 0")
    @Column(name = "numero_pc", nullable = false)
    private Integer numeroPc;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 24)
    private LoanStatus estado = LoanStatus.PENDIENTE_APROBACION;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @Column(name = "accepted_at")
    private OffsetDateTime acceptedAt;

    @PrePersist
    @PreUpdate
    private void validarReglasDeEstado() {
        if (this.numeroPc == null || this.numeroPc <= 0) {
            throw new IllegalStateException("numero_pc debe ser mayor que 0");
        }

        LoanStatus estadoActual = this.estado != null ? this.estado : LoanStatus.PENDIENTE_APROBACION;
        this.estado = estadoActual;

        if (estadoActual == LoanStatus.PENDIENTE_APROBACION && this.acceptedAt != null) {
            throw new IllegalStateException("accepted_at debe ser null cuando el estado es PENDIENTE_APROBACION");
        }

        if (estadoActual == LoanStatus.APROBADO_Y_FIRMADO && this.acceptedAt == null) {
            throw new IllegalStateException("accepted_at no puede ser null cuando el estado es APROBADO_Y_FIRMADO");
        }

        if (this.createdAt == null) {
            this.createdAt = OffsetDateTime.now();
        }
    }

    public enum LoanStatus {
        PENDIENTE_APROBACION,
        APROBADO_Y_FIRMADO
    }
}