package com.sena.controllabs.dto;

import com.sena.controllabs.entity.LoanEntity;
import com.sena.controllabs.entity.RoomEntity;
import com.sena.controllabs.entity.UserEntity;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public record LoanPatchRequest(
        UUID roomId,
        UUID instructorId,
        UUID guardaId,

        @Positive(message = "El numeroPc debe ser mayor que 0")
        Integer numeroPc
) {
    public void applyTo(LoanEntity entity, RoomEntity room, UserEntity instructor, UserEntity guarda) {
        if (entity == null) {
            return;
        }
        if (room != null) {
            entity.setRoom(room);
        }
        if (instructor != null) {
            entity.setInstructor(instructor);
        }
        if (guarda != null) {
            entity.setGuarda(guarda);
        }
        if (this.numeroPc != null) {
            entity.setNumeroPc(this.numeroPc);
        }
    }
}
