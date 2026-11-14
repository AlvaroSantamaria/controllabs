package com.sena.controllabs.controller;

import com.sena.controllabs.dto.LoanAcceptRequest;
import com.sena.controllabs.dto.LoanCreateRequest;
import com.sena.controllabs.dto.LoanResponse;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RequestMapping("/loans")
public interface LoanControllerApi {

    @PostMapping
    ResponseEntity<LoanResponse> createLoan(@Valid @RequestBody LoanCreateRequest request);

    @GetMapping
    ResponseEntity<List<LoanResponse>> getLoans(
            @RequestParam(required = false) String room,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate
    );

    @GetMapping("/{id}")
    ResponseEntity<LoanResponse> getLoanById(@PathVariable Long id);

    @PutMapping("/{id}/accept")
    ResponseEntity<LoanResponse> acceptLoan(
            @PathVariable Long id,
            @Valid @RequestBody LoanAcceptRequest request
    );
}
