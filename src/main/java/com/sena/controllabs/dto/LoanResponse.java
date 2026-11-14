package com.sena.controllabs.dto;

import java.time.LocalDateTime;

public record LoanResponse(
        Long id,
        String aula,
        Integer totalPcs,
        LocalDateTime fechaHoraRecibo,
        String nombreInstructor,
        String nombreGuarda,
        String estado
) {}