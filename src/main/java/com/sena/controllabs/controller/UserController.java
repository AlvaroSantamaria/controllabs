package com.sena.controllabs.controller;

import com.sena.controllabs.dto.UserCreateRequest;
import com.sena.controllabs.dto.UserPatchRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

@RestController
public class UserController implements UserControllerApi {

    @Override
    public ResponseEntity<List<Object>> getAllUsers() {
        return ResponseEntity.ok(Collections.emptyList());
    }

    @Override
    public ResponseEntity<Object> createUser(UserCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(request);
    }

    @Override
    public ResponseEntity<Object> getUserById(Long id) {
        return ResponseEntity.ok("Usuario con ID: " + id);
    }

    @Override
    public ResponseEntity<Object> patchUser(Long id, UserPatchRequest request) {
        return ResponseEntity.ok("Usuario " + id + " actualizado parcialmente.");
    }

    @Override
    public ResponseEntity<Void> deleteUser(Long id) {
        return ResponseEntity.noContent().build();
    }
}
