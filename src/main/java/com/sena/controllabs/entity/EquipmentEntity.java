package com.sena.controllabs.entity;

import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.*;
import java.util.UUID;

@Entity
@Table(name = "equipment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EquipmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "La placa SENA es obligatoria")
    @Size(max = 50, message = "La placa SENA no puede superar los 50 caracteres")
    @Column(name = "placa_sena", nullable = false, unique = true, length = 50)
    private String placaSena;

    @NotBlank(message = "El código de activo es obligatorio")
    @Size(max = 100, message = "El código de activo no puede superar los 100 caracteres")
    @Column(name = "codigo_activo", nullable = false, unique = true, length = 100)
    private String codigoActivo;

    @NotNull(message = "El tipo de equipo es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 50)
    private TipoStatus tipo;

    @NotNull(message = "El room_id es obligatorio")
    @Column(name = "room_id", nullable = false)
    private UUID roomId;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    private Estado estado = Estado.OPERATIVO;

    @PrePersist
    private void aplicarValoresPorDefecto() {
        if (this.estado == null) {
            this.estado = Estado.OPERATIVO;
        }
    }

    public enum TipoStatus {
        COMPUTADOR,
        MOUSE,
        TECLADO,
        CARGADOR,
        TELEVISOR,
        CONTROL_TV
    }

    public enum Estado {
        OPERATIVO,
        MANTENIMIENTO,
        FUERA_DE_SERVICIO
    }
}
