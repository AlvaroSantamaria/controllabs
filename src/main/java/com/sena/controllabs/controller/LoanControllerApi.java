package com.sena.controllabs.controller;

import com.sena.controllabs.dto.LoanAcceptRequest;
import com.sena.controllabs.dto.LoanCreateRequest;
import com.sena.controllabs.dto.LoanResponse;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.OffsetDateTime;
import java.util.List;

@RequestMapping("/loans")
public interface LoanControllerApi {

    @GetMapping
    ResponseEntity<List<LoanResponse>> getLoans(
            @RequestParam(required = false) String room,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime startDate
    );

    @PostMapping
    ResponseEntity<LoanResponse> createLoan(@Valid @RequestBody LoanCreateRequest request);

    @GetMapping("/{id}")
    ResponseEntity<LoanResponse> getLoanById(@PathVariable Long id);

    @PatchMapping("/{id}/accept")
    ResponseEntity<LoanResponse> acceptLoan(
            @PathVariable Long id,
            @Valid @RequestBody LoanAcceptRequest request
    );

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteLoan(@PathVariable Long id);
}
