package com.k4.codigoClase.service.impl;

import com.k4.codigoClase.dto.request.VentaRequestDto;
import com.k4.codigoClase.dto.response.VentaResponseDto;
import com.k4.codigoClase.mapper.VentaMapper;
import com.k4.codigoClase.model.Venta;
import com.k4.codigoClase.repository.DetalleVentaRepository;
import com.k4.codigoClase.repository.VentaRepository;
import com.k4.codigoClase.service.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
@Service
public class VentaServiceImpl implements VentaService {
    private final VentaRepository ventaRepository;
    private final VentaMapper ventaMapper;
    private final DetalleVentaRepository detalleVentaRepository;

    @Override
    public VentaResponseDto guardar(VentaRequestDto dto) {
        return ventaMapper.entityToDto(ventaRepository.save(ventaMapper.dtoToEntity(dto)));
    }

    @Override
    public VentaResponseDto actualizar(VentaRequestDto dto, Long id) {
        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
        ventaMapper.updateEntityFromDto(dto, venta);
        return ventaMapper.entityToDto(ventaRepository.save(venta));
    }

    @Override
    public List<VentaResponseDto> listar() {
        return ventaRepository.findAll().stream().map(ventaMapper::entityToDto).toList();
    }

    @Override
    public VentaResponseDto buscarId(Long id) {
        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
        return ventaMapper.entityToDto(venta);
    }

    @Override
    public void eliminar(Long id) {
        if (detalleVentaRepository.existsByVentaId(id))
            throw new RuntimeException("Error, la venta tiene detalles registrados.");
        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta a eliminar no encontrada"));
        ventaRepository.delete(venta);
    }

    @Override
    public List<VentaResponseDto> filtrarClienteTotalMayorQue(Long cliente, BigDecimal total) {
        return ventaRepository.findByClienteAndTotalGreaterThanOrderByTotalDesc(cliente, total)
                .stream().map(ventaMapper::entityToDto).toList();
    }

    @Override
    public VentaResponseDto actualizarVueltos(Long id, BigDecimal vueltos) {
        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no existe"));
        venta.setVueltos(vueltos);
        return ventaMapper.entityToDto(ventaRepository.save(venta));
    }
}
