package com.k4.proyecto_springboot_k4.service.impl;

import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_springboot_k4.mapper.VentaMapper;
import com.k4.proyecto_springboot_k4.model.Venta;
import com.k4.proyecto_springboot_k4.repository.VentaRepository;
import com.k4.proyecto_springboot_k4.service.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
@Service
public class VentaServiceImpl implements VentaService {
    private final VentaRepository ventaRepository;
    private final VentaMapper ventaMapper;

    @Override
    public VentaResponseDto guardar(VentaRequestDto dto) {
        return VentaMapper.EntityToDto(ventaRepository.save(VentaMapper.DtoToEntity(dto)));
    }

    @Override
    public List<VentaResponseDto> listar() {
        return ventaRepository.findAll().stream().map(VentaMapper::EntityToDto).toList();
    }

    @Override
    public VentaResponseDto buscarId(Long id) {
        Venta v = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta No Encontrada"));
        return VentaMapper.EntityToDto(v);
    }

    @Override
    public List<VentaResponseDto> filtrarClienteTotalMayorQue(Long cliente, BigDecimal total) {
        return ventaRepository.findByClienteAndTotalGreaterThan(cliente, total).stream()
                .map(VentaMapper::EntityToDto).toList();
    }
}