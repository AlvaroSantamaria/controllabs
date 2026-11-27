package com.sena.controllabs.service.impl;

import com.sena.controllabs.dto.LoanAcceptRequest;
import com.sena.controllabs.dto.LoanCreateRequest;
import com.sena.controllabs.dto.LoanResponse;
import com.sena.controllabs.entity.LoanEntity;
import com.sena.controllabs.entity.RoomEntity;
import com.sena.controllabs.entity.UserEntity;
import com.sena.controllabs.repository.LoanRepository;
import com.sena.controllabs.repository.RoomRepository;
import com.sena.controllabs.repository.UserRepository;
import com.sena.controllabs.service.LoanService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public LoanServiceImpl(
            LoanRepository loanRepository,
            RoomRepository roomRepository,
            UserRepository userRepository
    ) {
        this.loanRepository = loanRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<LoanEntity> findAll() {
        return loanRepository.findAll();
    }

    @Override
    public Optional<LoanEntity> findById(Long id) {
        return loanRepository.findById(id);
    }

    @Override
    @Transactional
    public LoanEntity save(LoanEntity loan) {
        return loanRepository.save(loan);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        loanRepository.deleteById(id);
    }

    @Override
    @Transactional
    public LoanResponse createLoan(LoanCreateRequest request) {
        RoomEntity room = roomRepository.findById(request.roomId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sala no encontrada"));
        UserEntity instructor = userRepository.findById(request.instructorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Instructor no encontrado"));
        UserEntity guarda = userRepository.findById(request.guardaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Guarda no encontrado"));

        LoanEntity entity = request.toEntity(room, instructor, guarda);
        LoanEntity saved = loanRepository.save(entity);
        return LoanResponse.fromEntity(saved);
    }

    @Override
    public List<LoanResponse> getLoans(String room, OffsetDateTime startDate) {
        return loanRepository.findAll().stream()
                .filter(loan -> room == null || room.isBlank() ||
                        (loan.getRoom() != null && room.equalsIgnoreCase(loan.getRoom().getNombre())))
                .filter(loan -> startDate == null ||
                        (loan.getCreatedAt() != null && !loan.getCreatedAt().isBefore(startDate)))
                .map(LoanResponse::fromEntity)
                .toList();
    }

    @Override
    public LoanResponse getLoanById(Long id) {
        LoanEntity entity = loanRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Préstamo no encontrado"));
        return LoanResponse.fromEntity(entity);
    }

    @Override
    @Transactional
    public LoanResponse acceptLoan(Long id, LoanAcceptRequest request) {
        LoanEntity entity = loanRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Préstamo no encontrado"));

        if (request == null || request.firmaDigital() == null || request.firmaDigital().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La firma digital del instructor es obligatoria");
        }

        entity.setEstado(LoanEntity.LoanStatus.APROBADO_Y_FIRMADO);
        entity.setAcceptedAt(OffsetDateTime.now());

        LoanEntity updated = loanRepository.save(entity);
        return LoanResponse.fromEntity(updated);
    }
}