package com.sena.controllabs.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "rooms")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class RoomEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
    @Column(name = "nombre", nullable = false, unique = true, length = 100)
    private String nombre;

    @NotBlank(message = "El bloque es obligatorio")
    @Size(max = 50, message = "El bloque no puede superar los 50 caracteres")
    @Column(name = "bloque", nullable = false, length = 50)
    private String bloque;

    @NotNull(message = "La capacidad de PCs es obligatoria")
    @PositiveOrZero(message = "La capacidad de PCs debe ser mayor o igual a 0")
    @Column(name = "capacidad_pcs", nullable = false)
    private Integer capacidadPcs;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    private RoomStatus estado = RoomStatus.OPERATIVO;

    @PrePersist
    @PreUpdate
    private void validarReglas() {
        if (this.capacidadPcs == null || this.capacidadPcs < 0) {
            throw new IllegalStateException("capacidad_pcs debe ser mayor o igual a 0");
        }
        if (this.estado == null) {
            this.estado = RoomStatus.OPERATIVO;
        }
    }

    public enum RoomStatus {
        OPERATIVO,
        MANTENIMIENTO,
        INACTIVO
    }
}
