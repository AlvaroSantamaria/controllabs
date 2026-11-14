package com.sena.controllabs.controller;

import com.sena.controllabs.dto.UserCreateRequest;
import com.sena.controllabs.dto.UserPatchRequest;
// import com.sena.controllabs.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/users")
public interface UserControllerApi {

    @GetMapping
    ResponseEntity<List<Object>> getAllUsers();

    @PostMapping
    ResponseEntity<Object> createUser(@Valid @RequestBody UserCreateRequest request);

    @GetMapping("/{id}")
    ResponseEntity<Object> getUserById(@PathVariable Long id);

    @PatchMapping("/{id}")
    ResponseEntity<Object> patchUser(@PathVariable Long id, @RequestBody UserPatchRequest request);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteUser(@PathVariable Long id);
}