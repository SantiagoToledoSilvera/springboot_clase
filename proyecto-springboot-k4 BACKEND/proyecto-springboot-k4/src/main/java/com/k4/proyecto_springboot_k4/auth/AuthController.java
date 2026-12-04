package com.k4.proyecto_springboot_k4.auth;

import com.k4.proyecto_springboot_k4.config.JwtService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "Autenticación", description = "Inicio de sesión y generación del token JWT")
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final JwtService jwtService;

    //http://localhost:8080/auth/login  -> Body JSON: {"username": "admin", "password": "1234"}
    @Operation(
            summary = "Iniciar sesión",
            description = "Valida el usuario y la contraseña y devuelve un token JWT válido por 30 minutos. "
                    + "Copia el token y pégalo en el botón Authorize de Swagger."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Login correcto, se devuelve el token"),
                    @ApiResponse(responseCode = "400", description = "Credenciales invalidas o datos incompletos"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @SecurityRequirements()
    @PostMapping("/login")
    public Map<String, String> login(@Valid @RequestBody LoginRequest request){
        if(request.username().equals("admin1234")
                && request.password().equals("NicolleCamilaPineros08")){
            String token = jwtService.generateToken(request.username());
            return Map.of("token", token);
        }
        throw new RuntimeException("Credenciales invalidas!");
    }
}