package com.k4.codigoClase.service;

import com.k4.codigoClase.dto.request.VentaRequestDto;
import com.k4.codigoClase.dto.response.VentaResponseDto;

import java.math.BigDecimal;
import java.util.List;

public interface VentaService {

    VentaResponseDto guardar(VentaRequestDto dto);

    VentaResponseDto actualizar(VentaRequestDto dto, Long id);

    List<VentaResponseDto> listar();

    VentaResponseDto buscarId(Long id);

    void eliminar(Long id);

    List<VentaResponseDto> filtrarClienteTotalMayorQue(Long cliente, BigDecimal total);

    VentaResponseDto actualizarVueltos(Long id, BigDecimal vueltos);
}
