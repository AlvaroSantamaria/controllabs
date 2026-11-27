package com.sena.controllabs.dto;

import com.sena.controllabs.entity.LoanEntity;
import com.sena.controllabs.entity.RoomEntity;
import com.sena.controllabs.entity.UserEntity;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public record LoanCreateRequest(
        @NotNull(message = "El roomId es obligatorio")
        UUID roomId,

        @NotNull(message = "El instructorId es obligatorio")
        UUID instructorId,

        @NotNull(message = "El guardaId es obligatorio")
        UUID guardaId,

        @NotNull(message = "El numeroPc es obligatorio")
        @Positive(message = "El numeroPc debe ser mayor que 0")
        Integer numeroPc
) {
        public LoanEntity toEntity(RoomEntity room, UserEntity instructor, UserEntity guarda) {
                LoanEntity entity = new LoanEntity();
                entity.setRoom(room);
                entity.setInstructor(instructor);
                entity.setGuarda(guarda);
                entity.setNumeroPc(this.numeroPc);
                entity.setEstado(LoanEntity.LoanStatus.PENDIENTE_APROBACION);
                entity.setAcceptedAt(null);
                return entity;
        }
}