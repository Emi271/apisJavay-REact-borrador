package com.programacion4.gestioninmobiliariabackend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Pago {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne private Contrato contrato;
    private LocalDate fechaPago;
    private Double monto;
    private String estado; // PENDIENTE, PAGADO, ATRASADO
}
