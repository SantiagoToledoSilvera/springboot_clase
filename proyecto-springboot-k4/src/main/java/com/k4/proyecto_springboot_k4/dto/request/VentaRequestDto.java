package com.k4.proyecto_springboot_k4.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

@Schema(description = "Datos para registrar una venta")
public record VentaRequestDto(
        @Schema(description = "Lo genera la base de datos, no se envía", hidden = true)
        Long id,

        @Schema(description = "Total de la venta", example = "55000")
        @NotNull(message = "El total de la venta no puede ser nulo")
        @Positive(message = "El total de la venta debe ser positivo")
        BigDecimal total,

        @Schema(description = "Vueltos entregados al cliente", example = "45000")
        @NotNull(message = "Los vueltos no pueden ser nulos")
        @PositiveOrZero(message = "El valor de los vueltos debe ser positivo o cero")
        BigDecimal vueltos,

        @Schema(description = "Id del cliente que realiza la compra", example = "98")
        @NotNull(message = "El cliente no puede ser nulo")
        @Positive(message = "El id del cliente debe ser positivo")
        Long cliente) {
}