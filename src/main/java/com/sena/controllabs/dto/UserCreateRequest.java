package com.sena.controllabs.dto;

import com.sena.controllabs.entity.UserEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserCreateRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 150, message = "El nombre no puede superar los 150 caracteres")
        String nombre,

        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "Debe ser un correo válido")
        @Size(max = 255, message = "El correo no puede superar los 255 caracteres")
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 8, max = 100, message = "La contraseña debe tener entre 8 y 100 caracteres")
        String password,

        @NotBlank(message = "El rol es obligatorio (ADMIN, GUARDA, INSTRUCTOR)")
        @Pattern(
                regexp = "^(ADMIN|GUARDA|INSTRUCTOR)$",
                message = "El rol debe ser ADMIN, GUARDA o INSTRUCTOR"
        )
        String rol
) {
        // Convierte este DTO directamente en una Entidad JPA
        public UserEntity toEntity() {
                UserEntity entity = new UserEntity();
                entity.setNombre(this.nombre != null ? this.nombre.trim() : null);
                entity.setEmail(this.email != null ? this.email.trim().toLowerCase() : null);
                entity.setPasswordHash(this.password);

                if (this.rol != null && !this.rol.isBlank()) {
                        entity.setRol(UserEntity.UserRole.valueOf(this.rol.trim().toUpperCase()));
                }

                entity.setActivo(true);
                return entity;
        }
}