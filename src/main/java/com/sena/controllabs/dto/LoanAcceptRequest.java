package com.sena.controllabs.dto;

import jakarta.validation.constraints.NotBlank;

public record LoanAcceptRequest(
        @NotBlank(message = "La firma digital del instructor es obligatoria")
        String firmaDigital,
        String observaciones
) {}