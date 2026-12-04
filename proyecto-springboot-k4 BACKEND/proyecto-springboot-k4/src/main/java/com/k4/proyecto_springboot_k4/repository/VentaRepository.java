package com.k4.proyecto_springboot_k4.repository;

import com.k4.proyecto_springboot_k4.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {

    // existsById(Long id) y count() ya vienen heredados de JpaRepository

    List<Venta> findByClienteAndTotalGreaterThan(Long cliente, BigDecimal valor);
}