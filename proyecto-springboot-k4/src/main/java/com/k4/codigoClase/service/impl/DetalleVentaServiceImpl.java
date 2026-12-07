package com.k4.codigoClase.service.impl;

import com.k4.codigoClase.dto.request.DetalleVentaRequestDto;
import com.k4.codigoClase.dto.response.DetalleVentaResponseDto;
import com.k4.codigoClase.mapper.DetalleVentaMapper;
import com.k4.codigoClase.mapper.ProductoMapper;
import com.k4.codigoClase.mapper.VentaMapper;
import com.k4.codigoClase.model.DetalleVenta;
import com.k4.codigoClase.model.Producto;
import com.k4.codigoClase.model.Venta;
import com.k4.codigoClase.repository.DetalleVentaRepository;
import com.k4.codigoClase.repository.ProductoRepository;
import com.k4.codigoClase.repository.VentaRepository;
import com.k4.codigoClase.service.DetalleVentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class DetalleVentaServiceImpl implements DetalleVentaService {
    private final DetalleVentaRepository detalleVentaRepository;
    private final ProductoRepository productoRepository;
    private final VentaRepository ventaRepository;
    private final DetalleVentaMapper detalleVentaMapper;
    private final ProductoMapper productoMapper;
    private final VentaMapper ventaMapper;

    // Crear un detalle descuenta el stock del producto
    @Override
    @Transactional
    public DetalleVentaResponseDto guardar(DetalleVentaRequestDto dto) {
        Producto producto = buscarProducto(dto.productoId());
        Venta venta = buscarVenta(dto.ventaId());
        descontarStock(producto, dto.cantidad());
        DetalleVenta detalle = detalleVentaRepository
                .save(detalleVentaMapper.dtoToEntity(dto, producto, venta));
        return armarRespuesta(detalle);
    }

    // Actualizar devuelve el stock anterior y descuenta el nuevo
    @Override
    @Transactional
    public DetalleVentaResponseDto actualizar(DetalleVentaRequestDto dto, Long id) {
        DetalleVenta detalle = detalleVentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle no existe"));
        Producto productoNuevo = buscarProducto(dto.productoId());
        Venta ventaNueva = buscarVenta(dto.ventaId());

        reponerStock(detalle.getProducto(), detalle.getCantidad());
        descontarStock(productoNuevo, dto.cantidad());

        detalleVentaMapper.updateEntityFromDto(detalle, dto, productoNuevo, ventaNueva);
        return armarRespuesta(detalleVentaRepository.save(detalle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DetalleVentaResponseDto> listar() {
        return detalleVentaRepository.findAll().stream().map(this::armarRespuesta).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DetalleVentaResponseDto buscarId(Long id) {
        DetalleVenta detalle = detalleVentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle no existe"));
        return armarRespuesta(detalle);
    }

    // Eliminar un detalle devuelve las unidades al stock
    @Override
    @Transactional
    public void eliminar(Long id) {
        DetalleVenta detalle = detalleVentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle a eliminar no encontrado"));
        reponerStock(detalle.getProducto(), detalle.getCantidad());
        detalleVentaRepository.delete(detalle);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DetalleVentaResponseDto> listarPorVenta(Long ventaId) {
        if (!ventaRepository.existsById(ventaId))
            throw new RuntimeException("Venta no encontrada");
        return detalleVentaRepository.findByVentaId(ventaId).stream()
                .map(this::armarRespuesta).toList();
    }

    // ---------- Metodos de apoyo ----------

    private Producto buscarProducto(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    private Venta buscarVenta(Long id) {
        return ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
    }

    private void descontarStock(Producto producto, Integer cantidad) {
        if (producto.getStock() < cantidad)
            throw new RuntimeException("Stock insuficiente, disponible: " + producto.getStock());
        producto.setStock(producto.getStock() - cantidad);
        productoRepository.save(producto);
    }

    private void reponerStock(Producto producto, Integer cantidad) {
        producto.setStock(producto.getStock() + cantidad);
        productoRepository.save(producto);
    }

    // Arma el JSON de respuesta con los sub-objetos producto y venta
    private DetalleVentaResponseDto armarRespuesta(DetalleVenta detalle) {
        return DetalleVentaMapper.entityToDto(detalle,
                productoMapper.entityToDtoDetalle(detalle.getProducto()),
                ventaMapper.entityToDto(detalle.getVenta()));
    }
}
