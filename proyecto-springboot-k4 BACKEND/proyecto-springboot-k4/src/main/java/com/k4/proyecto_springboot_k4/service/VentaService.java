package com.k4.proyecto_springboot_k4.service;

import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.VentaResponseDto;

import java.math.BigDecimal;
import java.util.List;

public interface VentaService {
    VentaResponseDto guardar(VentaRequestDto dto);

    List<VentaResponseDto> listar();

    VentaResponseDto buscarId(Long id);

    //Funciones que harán uso del contrato en el Repository
    List<VentaResponseDto> filtrarClienteTotalMayorQue(Long cliente, BigDecimal total);
}