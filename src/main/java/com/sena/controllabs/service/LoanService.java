package com.sena.controllabs.service;

import com.sena.controllabs.entity.LoanEntity;

import java.util.List;
import java.util.Optional;

public interface LoanService {
    List<LoanEntity> findAll();
    Optional<LoanEntity> findById(Long id);
    LoanEntity save(LoanEntity loan);
}
