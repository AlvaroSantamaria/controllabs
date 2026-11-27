package com.sena.controllabs.controller;

import com.sena.controllabs.dto.LoanAcceptRequest;
import com.sena.controllabs.dto.LoanCreateRequest;
import com.sena.controllabs.dto.LoanResponse;
import com.sena.controllabs.service.LoanService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
public class LoanController implements LoanControllerApi {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @Override
    public ResponseEntity<List<LoanResponse>> getLoans(String room, OffsetDateTime startDate) {
        return ResponseEntity.ok(loanService.getLoans(room, startDate));
    }

    @Override
    public ResponseEntity<LoanResponse> createLoan(LoanCreateRequest request) {
        LoanResponse created = loanService.createLoan(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Override
    public ResponseEntity<LoanResponse> getLoanById(Long id) {
        return ResponseEntity.ok(loanService.getLoanById(id));
    }

    @Override
    public ResponseEntity<LoanResponse> acceptLoan(Long id, LoanAcceptRequest request) {
        return ResponseEntity.ok(loanService.acceptLoan(id, request));
    }

    @Override
    public ResponseEntity<Void> deleteLoan(Long id) {
        loanService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
