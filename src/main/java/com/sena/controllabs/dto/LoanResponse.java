package com.sena.controllabs.dto;

import com.sena.controllabs.entity.LoanEntity;

import java.time.OffsetDateTime;
import java.util.UUID;

public record LoanResponse(
        Long id,
        UUID roomId,
        String roomNombre,
        UUID instructorId,
        UUID guardaId,
        Integer numeroPc,
        String estado,
        OffsetDateTime createdAt,
        OffsetDateTime acceptedAt
) {
    public static LoanResponse fromEntity(LoanEntity entity) {
        if (entity == null) {
            return null;
        }

        UUID roomId = entity.getRoom() != null ? entity.getRoom().getId() : null;
        String roomNombre = entity.getRoom() != null ? entity.getRoom().getNombre() : null;
        UUID instructorId = entity.getInstructor() != null ? entity.getInstructor().getId() : null;
        UUID guardaId = entity.getGuarda() != null ? entity.getGuarda().getId() : null;
        String estadoValue = entity.getEstado() != null
                ? entity.getEstado().name()
                : LoanEntity.LoanStatus.PENDIENTE_APROBACION.name();

        return new LoanResponse(
                entity.getId(),
                roomId,
                roomNombre,
                instructorId,
                guardaId,
                entity.getNumeroPc(),
                estadoValue,
                entity.getCreatedAt(),
                entity.getAcceptedAt()
        );
    }
}