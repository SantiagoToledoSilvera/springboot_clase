package com.k4.codigoClase.repository;

import com.k4.codigoClase.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {

    // Ventas de un cliente con total mayor al indicado, de la mas alta a la mas baja
    List<Venta> findByClienteAndTotalGreaterThanOrderByTotalDesc(Long cliente, BigDecimal total);
}
