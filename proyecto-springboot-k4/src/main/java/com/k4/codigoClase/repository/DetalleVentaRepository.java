package com.k4.codigoClase.repository;

import com.k4.codigoClase.model.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {

    boolean existsByProductoId(Long id);

    boolean existsByVentaId(Long id);

    List<DetalleVenta> findByVentaId(Long ventaId);
}
