package com.sena.controllabs.dto;

import com.sena.controllabs.entity.UserEntity;
import java.time.OffsetDateTime;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String nombre,
        String email,
        String rol,
        Boolean activo,
        OffsetDateTime createdAt
) {
    // Convierte una Entidad JPA en DTO de respuesta sin exponer passwordHash
    public static UserResponse fromEntity(UserEntity entity) {
        return new UserResponse(
                entity.getId(),
                entity.getNombre(),
                entity.getEmail(),
                entity.getRol() != null ? entity.getRol().name() : null,
                entity.getActivo(),
                entity.getCreatedAt()
        );
    }
}