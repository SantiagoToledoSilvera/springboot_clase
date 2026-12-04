package com.k4.proyecto_springboot_k4.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para actualizar solo el nombre de un producto")
public record ActualizarNombreProductoDto(
        @Schema(description = "Nuevo nombre del producto", example = "Laptop Gamer Pro")
        @NotNull(message = "El nombre no puede ser nulo")
        @NotBlank(message = "El nombre debe tener un valor")
        @Size(min = 2, max = 50, message = "El nombre debe estar en 2 y 50 caracteres")
        String nombre) {
}