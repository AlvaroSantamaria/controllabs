package com.sena.controllabs.dto;

import com.sena.controllabs.entity.UserEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserPatchRequest(
        @Size(max = 150, message = "El nombre no puede superar los 150 caracteres")
        String nombre,

        @Email(message = "Debe ser un correo válido")
        @Size(max = 255, message = "El correo no puede superar los 255 caracteres")
        String email,

        @Size(min = 8, max = 100, message = "La contraseña debe tener entre 8 y 100 caracteres")
        String password,

        @Pattern(
                regexp = "^(ADMIN|GUARDA|INSTRUCTOR)$",
                message = "El rol debe ser ADMIN, GUARDA o INSTRUCTOR"
        )
        String rol,

        Boolean activo
) {
    // Aplica solo los campos no nulos sobre una entidad existente
    public void applyToEntity(UserEntity entity) {
        if (this.nombre != null && !this.nombre.isBlank()) {
            entity.setNombre(this.nombre.trim());
        }
        if (this.email != null && !this.email.isBlank()) {
            entity.setEmail(this.email.trim().toLowerCase());
        }
        if (this.password != null && !this.password.isBlank()) {
            entity.setPasswordHash(this.password);
        }
        if (this.rol != null && !this.rol.isBlank()) {
            entity.setRol(UserEntity.UserRole.valueOf(this.rol.trim().toUpperCase()));
        }
        if (this.activo != null) {
            entity.setActivo(this.activo);
        }
    }
}