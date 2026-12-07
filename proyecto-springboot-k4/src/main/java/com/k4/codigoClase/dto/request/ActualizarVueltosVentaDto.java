package com.k4.codigoClase.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

@Schema(description = "Datos para actualizar solo los vueltos de una venta")
public record ActualizarVueltosVentaDto(
        @Schema(description = "Nuevo valor de los vueltos", example = "10000")
        @NotNull(message = "Los vueltos no pueden ser nulos")
        @PositiveOrZero(message = "Los vueltos deben ser positivos o cero")
        @Digits(integer = 10, fraction = 2, message = "Los vueltos tienen un formato invalido")
        BigDecimal vueltos) {
}
