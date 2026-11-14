package com.sena.controllabs.dto;

public record UserPatchRequest(
        String rol,
        String status,
        String password
) {}