package com.k4.proyecto_springboot_k4.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

//Agrego esto para que valide y no muestre error con username: el NullPointerException

@Schema(description = "Credenciales para iniciar sesión")
public record LoginRequest(
        @Schema(description = "Nombre de usuario", example = "admin1234")
        @NotBlank(message = "El usuario es obligatorio")
        String username,

        @Schema(description = "Contraseña", example = "NicolleCamilaPineros08")
        @NotBlank(message = "La contraseña es obligatoria")
        String password) {
}
