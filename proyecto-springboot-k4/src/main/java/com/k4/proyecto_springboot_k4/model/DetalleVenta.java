package com.k4.proyecto_springboot_k4.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Integer cantidad;
    @Column(nullable = false)
    private BigDecimal subtotal;
    @ManyToOne // Partimos de la entidad a lo que queremos referenciar
    @JoinColumn(name= "producto_id", nullable = false)
    private Producto producto;
    @ManyToOne(fetch = FetchType.LAZY) // Siempre lazy para no recargar con Eager
    @JoinColumn(name = "venta_id", nullable = false)
    private Venta venta;
}
