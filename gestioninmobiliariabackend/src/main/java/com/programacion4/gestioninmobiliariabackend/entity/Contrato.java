package com.programacion4.gestioninmobiliariabackend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Contrato {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne private Propiedad propiedad;
    @ManyToOne private Cliente propietario;
    @ManyToOne private Cliente inquilino;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Double montoMensual;
    private String estado; // ACTIVO, FINALIZADO, CANCELADO
}
