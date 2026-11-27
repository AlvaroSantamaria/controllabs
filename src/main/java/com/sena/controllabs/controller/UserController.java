package com.sena.controllabs.controller;

import com.sena.controllabs.dto.UserCreateRequest;
import com.sena.controllabs.dto.UserPatchRequest;
import com.sena.controllabs.dto.UserResponse;
import com.sena.controllabs.entity.UserEntity;
import com.sena.controllabs.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
public class UserController implements UserControllerApi {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Override
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.findAll().stream()
                .map(UserResponse::fromEntity)
                .toList();
        return ResponseEntity.ok(users);
    }

    @Override
    public ResponseEntity<UserResponse> createUser(UserCreateRequest request) {
        UserEntity created = userService.save(request.toEntity());
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.fromEntity(created));
    }

    @Override
    public ResponseEntity<UserResponse> getUserById(UUID id) {
        return userService.findById(id)
                .map(user -> ResponseEntity.ok(UserResponse.fromEntity(user)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<UserResponse> patchUser(UUID id, UserPatchRequest request) {
        return userService.findById(id)
                .map(existing -> {
                    request.applyToEntity(existing);
                    UserEntity updated = userService.save(existing);
                    return ResponseEntity.ok(UserResponse.fromEntity(updated));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<Void> deleteUser(UUID id) {
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}