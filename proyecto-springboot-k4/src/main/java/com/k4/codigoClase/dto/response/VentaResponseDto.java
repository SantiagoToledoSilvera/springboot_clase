package com.k4.codigoClase.dto.response;

import java.math.BigDecimal;

public record VentaResponseDto(
        Long id,
        BigDecimal total,
        Long cliente,
        BigDecimal vueltos
) {
}
