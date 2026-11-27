package com.sena.controllabs.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoanAcceptRequest(
        @NotBlank(message = "La firma digital del instructor es obligatoria")
        @Size(max = 255, message = "La firma digital no puede superar los 255 caracteres")
        String firmaDigital,

        @Size(max = 500, message = "Las observaciones no pueden superar los 500 caracteres")
        String observaciones
) {
}