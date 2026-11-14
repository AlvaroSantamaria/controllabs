package com.sena.controllabs.controller;

import com.sena.controllabs.dto.LoanAcceptRequest;
import com.sena.controllabs.dto.LoanCreateRequest;
import com.sena.controllabs.dto.LoanResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@RestController
public class LoanController implements LoanControllerApi {

    @Override
    public ResponseEntity<LoanResponse> createLoan(LoanCreateRequest request) {
        // Lógica de negocio simulada para el registro del guarda
        LoanResponse response = new LoanResponse(
                1L, request.aula(), request.totalPcs(), request.fechaHoraRecibo(),
                request.nombreInstructor(), request.nombreGuarda(), "PENDING"
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<List<LoanResponse>> getLoans(String room, LocalDateTime startDate) {
        return ResponseEntity.ok(Collections.emptyList());
    }

    @Override
    public ResponseEntity<LoanResponse> getLoanById(Long id) {
        return ResponseEntity.ok(new LoanResponse(
                id, "Ambiente 301", 20, LocalDateTime.now(),
                "Carlos Pérez", "Alberto Gómez", "PENDING"
        ));
    }

    @Override
    public ResponseEntity<LoanResponse> acceptLoan(Long id, LoanAcceptRequest request) {
        return ResponseEntity.ok(new LoanResponse(
                id, "Ambiente 301", 20, LocalDateTime.now(),
                "Carlos Pérez", "Alberto Gómez", "ACCEPTED"
        ));
    }
}