package com.k4.proyecto_springboot_k4.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "venta")
@Setter @Getter
@AllArgsConstructor @NoArgsConstructor
// con @Data se nombraría todo lo anterior, pero es preferible hacer manual lo necesario

public class Venta {

    // Nombrar llave primaria
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) // dice que el campo es not null
    private BigDecimal total;
    @Column(nullable = false)
    private Long cliente;
    @Column(nullable = false)
    private BigDecimal vueltos;
}
    //BigDecimal almacena datos mucho más grandes que double
    // Long almacena más grandes que int
    // Estos están acá, mientras que double e int los usamos en la bd

