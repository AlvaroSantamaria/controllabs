package com.sena.controllabs.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "equipment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EquipmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true,  length = 50)
    private String placaSena;

    @Column(nullable = false, unique = true,  length = 100)
    private String codigoActivo;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 50)
    private TipoStatus tipo;

    @Column(name = "room_id", nullable = false)
    private UUID roomId;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    private Estado estado = Estado.OPERATIVO;

    public enum TipoStatus {
        COMPUTADOR, MOUSE, TECLADO, CARGADOR, TELEVISOR, CONTROL_TV
    }

    public enum Estado {
        OPERATIVO, MANTENIMIENTO, FUERA_DE_SERVICIO
    }
}
