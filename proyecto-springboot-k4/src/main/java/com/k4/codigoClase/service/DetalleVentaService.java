package com.k4.codigoClase.service;

import com.k4.codigoClase.dto.request.DetalleVentaRequestDto;
import com.k4.codigoClase.dto.response.DetalleVentaResponseDto;

import java.util.List;

public interface DetalleVentaService {

    DetalleVentaResponseDto guardar(DetalleVentaRequestDto dto);

    DetalleVentaResponseDto actualizar(DetalleVentaRequestDto dto, Long id);

    List<DetalleVentaResponseDto> listar();

    DetalleVentaResponseDto buscarId(Long id);

    void eliminar(Long id);

    List<DetalleVentaResponseDto> listarPorVenta(Long ventaId);
}
