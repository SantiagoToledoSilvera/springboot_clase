package com.k4.proyecto_springboot_k4.dto.response;

import java.math.BigDecimal;

/*
 * {
 *   "id": 56,
 *   "cantidad": 2,
 *   "subtotal": 55000,
 *   "productoId": 4,
 *   "ventaId": 5
 * }
 *
 * {
 *   "id": 56,
 *   "cantidad": 2,
 *   "subtotal": 55000,
 *   "producto": {
 *       "id": 4,
 *       "nombre": "papa",
 *       "marca": "campesino",
 *       "precioCompra": 5000
 *       "precioVenta": 22500
 *       "stock": 56
 *   }
 *   "venta": {
 *       "id": 5,
 *       "cliente": 98,
 *       "total": 55000
 *       "vueltos: 45000
 *   }
 * }
 */


public record DetalleVentaResponseDto(
        Long id,
        Integer cantidad,
        BigDecimal subtotal,
        ProductoDetalleResponseDto producto,
        VentaResponseDto venta) {
}
