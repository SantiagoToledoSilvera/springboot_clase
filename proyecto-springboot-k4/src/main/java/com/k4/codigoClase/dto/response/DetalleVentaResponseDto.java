package com.k4.codigoClase.dto.response;

import java.math.BigDecimal;

/*
 * {
 *   "id": 56,
 *   "cantidad": 2,
 *   "subtotal": 55000,
 *   "producto": { "id": 4, "nombre": "papa", "marca": "campesino", "precioVenta": 22500 },
 *   "venta":    { "id": 5, "total": 55000, "cliente": 98, "vueltos": 45000 }
 * }
 */
public record DetalleVentaResponseDto(
        Long id,
        Integer cantidad,
        BigDecimal subtotal,
        ProductoDetalleResponseDto producto,
        VentaResponseDto venta) {
}
