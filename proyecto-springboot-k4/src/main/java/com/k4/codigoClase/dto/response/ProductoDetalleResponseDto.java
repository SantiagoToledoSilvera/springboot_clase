package com.k4.codigoClase.dto.response;

import java.math.BigDecimal;

public record ProductoDetalleResponseDto(
        Long id,
        String nombre,
        String marca,
        BigDecimal precioVenta
) {
}