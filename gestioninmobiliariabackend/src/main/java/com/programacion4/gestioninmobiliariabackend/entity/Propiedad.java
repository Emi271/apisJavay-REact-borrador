package com.programacion4.gestioninmobiliariabackend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Propiedad {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String direccion;
    private String tipo;
    private Double precio;
    private String estado;

    @ManyToOne
    @JoinColumn(name="zona_id")
    private Zona zona;
}
