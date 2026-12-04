package com.campus.proyecto.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "venta")
@Setter @Getter
@AllArgsConstructor  @NoArgsConstructor
public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private BigDecimal total;
    @Column(nullable = false)
    private long cliente;
    @Column(nullable = false)
    private BigDecimal vueltos;
}
