package com.sena.controllabs.service;

import com.sena.controllabs.dto.LoanAcceptRequest;
import com.sena.controllabs.dto.LoanCreateRequest;
import com.sena.controllabs.dto.LoanResponse;
import com.sena.controllabs.entity.LoanEntity;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

public interface LoanService {
    List<LoanEntity> findAll();
    Optional<LoanEntity> findById(Long id);
    LoanEntity save(LoanEntity loan);
    void deleteById(Long id);

    LoanResponse createLoan(LoanCreateRequest request);
    List<LoanResponse> getLoans(String room, OffsetDateTime startDate);
    LoanResponse getLoanById(Long id);
    LoanResponse acceptLoan(Long id, LoanAcceptRequest request);
}
