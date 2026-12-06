package com.k4.proyecto_springboot_k4.dto.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

@Schema(description = "Datos para registrar o actualizar un detalle de venta")
public record DetalleVentaRequestDto(
        @Schema(description = "Cantidad de unidades vendidas", example = "2")
        @NotNull(message = "La cantidad no puede ser nula")
        @Positive(message = "La cantidad debe ser positiva")
        Integer cantidad,

        @Schema(description = "Subtotal del detalle (cantidad x precio)", example = "55000")
        @NotNull(message = "El subtotal no puede ser nulo")
        @Positive(message = "El subtotal de compra debe ser positivo")
        BigDecimal subtotal,

        @Schema(description = "Id del producto vendido", example = "4")
        @NotNull(message = "El id del producto no puede ser nulo")
        @Positive(message = "El id del producto debe ser positivo")
        Long productoId,

        @Schema(description = "Id de la venta a la que pertenece el detalle", example = "5")
        @NotNull(message = "El id de la venta no puede ser nulo")
        @Positive(message = "El id de la venta debe ser positivo")
        Long ventaId
) {
}