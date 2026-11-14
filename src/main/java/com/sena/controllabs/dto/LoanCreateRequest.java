package com.sena.controllabs.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record LoanCreateRequest(
        @NotBlank(message = "El aula es obligatoria")
        String aula,

        @NotNull(message = "El total de PCs es obligatorio")
        @Min(value = 1, message = "Debe haber al menos 1 PC registrado")
        Integer totalPcs,

        @NotNull(message = "La cantidad de mouses es obligatoria")
        @Min(value = 0, message = "El valor no puede ser negativo")
        Integer mouses,

        @NotNull(message = "La cantidad de teclados es obligatoria")
        @Min(value = 0, message = "El valor no puede ser negativo")
        Integer teclados,

        @NotNull(message = "La cantidad de cargadores es obligatoria")
        @Min(value = 0, message = "El valor no puede ser negativo")
        Integer cargadores,

        @NotNull(message = "La fecha y hora de recibo son obligatorias")
        LocalDateTime fechaHoraRecibo,

        @NotNull(message = "La cantidad de TVs es obligatoria")
        @Min(value = 0, message = "El valor no puede ser negativo")
        Integer tvs,

        @NotNull(message = "El control de TV es obligatorio")
        Boolean controlTv,

        @NotBlank(message = "El nombre del instructor es obligatorio")
        String nombreInstructor,

        @NotBlank(message = "El teléfono del instructor es obligatorio")
        String telefonoInstructor,

        @NotBlank(message = "El nombre del guarda es obligatorio")
        String nombreGuarda
) {}