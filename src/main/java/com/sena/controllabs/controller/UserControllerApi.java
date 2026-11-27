package com.sena.controllabs.controller;

import com.sena.controllabs.dto.UserCreateRequest;
import com.sena.controllabs.dto.UserPatchRequest;
import com.sena.controllabs.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/users")
public interface UserControllerApi {

    @GetMapping
    ResponseEntity<List<UserResponse>> getAllUsers();

    @PostMapping
    ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserCreateRequest request);

    @GetMapping("/{id}")
    ResponseEntity<UserResponse> getUserById(@PathVariable UUID id);

    @PatchMapping("/{id}")
    ResponseEntity<UserResponse> patchUser(@PathVariable UUID id, @Valid @RequestBody UserPatchRequest request);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteUser(@PathVariable UUID id);
}