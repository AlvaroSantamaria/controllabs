package com.sena.controllabs.service;

import com.sena.controllabs.entity.UserEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {
    List<UserEntity> findAll();
    Optional<UserEntity> findById(UUID id);
    UserEntity save(UserEntity user);
    void deleteById(UUID id);
}
