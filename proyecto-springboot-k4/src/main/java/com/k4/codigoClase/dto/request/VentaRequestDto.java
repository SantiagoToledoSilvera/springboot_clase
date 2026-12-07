package com.k4.codigoClase.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

@Schema(description = "Datos para crear o actualizar una venta")
public record VentaRequestDto(

        @Schema(description = "Total de la venta", example = "55000")
        @NotNull(message = "El total de la venta no puede ser nulo")
        @Positive(message = "El total de la venta debe ser positivo")
        @Digits(integer = 10, fraction = 2, message = "El total tiene un formato invalido")
        BigDecimal total,

        @Schema(description = "Id del cliente que realiza la compra", example = "98")
        @NotNull(message = "El cliente no puede ser nulo")
        @Positive(message = "El id del cliente debe ser positivo")
        Long cliente,

        @Schema(description = "Vueltos entregados al cliente", example = "45000")
        @NotNull(message = "Los vueltos no pueden ser nulos")
        @PositiveOrZero(message = "Los vueltos deben ser positivos o cero")
        @Digits(integer = 10, fraction = 2, message = "Los vueltos tienen un formato invalido")
        BigDecimal vueltos
) {
}
