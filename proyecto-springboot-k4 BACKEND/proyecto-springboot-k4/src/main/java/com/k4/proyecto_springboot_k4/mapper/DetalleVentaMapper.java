package com.k4.proyecto_springboot_k4.mapper;

import com.k4.proyecto_springboot_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_springboot_k4.dto.response.ProductoDetalleResponseDto;
import com.k4.proyecto_springboot_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_springboot_k4.model.DetalleVenta;
import com.k4.proyecto_springboot_k4.model.Producto;
import com.k4.proyecto_springboot_k4.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class DetalleVentaMapper {

    public static DetalleVentaResponseDto entityToDto(DetalleVenta detalleVenta,
                                                      ProductoDetalleResponseDto productoDto,
                                                      VentaResponseDto ventaDto) {
        return new DetalleVentaResponseDto(detalleVenta.getId(),
                detalleVenta.getCantidad(), detalleVenta.getSubtotal(), productoDto, ventaDto);
    }

    public void updateEntityFromDto(DetalleVenta detalleVenta, DetalleVentaRequestDto dto,
                                    Producto producto, Venta venta) {
        detalleVenta.setCantidad(dto.cantidad());
        detalleVenta.setProducto(producto);
        detalleVenta.setVenta(venta);
        detalleVenta.setSubtotal(dto.subtotal());
    }

    public DetalleVenta dtoToEntity(DetalleVentaRequestDto dto,
                                    Producto producto, Venta venta) {
        DetalleVenta detalleVenta = new DetalleVenta();
        detalleVenta.setCantidad(dto.cantidad());
        detalleVenta.setProducto(producto);
        detalleVenta.setVenta(venta);
        detalleVenta.setSubtotal(dto.subtotal());
        return detalleVenta;
    }
}