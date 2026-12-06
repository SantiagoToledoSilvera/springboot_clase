package com.k4.proyecto_springboot_k4.controller;

import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_springboot_k4.service.VentaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Ventas", description = "Registro y consulta de ventas")
@RestController //permite gestionar las solicitudes http.
//http://localhost:8080/api/venta
@RequestMapping("/api/venta")//url o el path que redirigirá a nuestra API.
@RequiredArgsConstructor
public class VentaController {
    private final VentaService ventaService;

    @Operation(
            summary = "Registrar una venta",
            description = "Crea una venta con el total, los vueltos y el id del cliente"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "201", description = "Venta creada correctamente"),
                    @ApiResponse(responseCode = "400", description = "Datos invalidos"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @PostMapping
    public ResponseEntity<VentaResponseDto> crear(@Valid @RequestBody VentaRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.guardar(dto));
    }

    @Operation(
            summary = "Listar ventas",
            description = "Devuelve todas las ventas registradas"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Lista de ventas (puede venir vacia)"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @GetMapping
    public ResponseEntity<List<VentaResponseDto>> listar(){
        return ResponseEntity.ok(ventaService.listar());
    }

    //http://localhost:8080/api/venta/1
    @Operation(
            summary = "Buscar venta por id",
            description = "Devuelve una venta especifica segun su id"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Venta encontrada"),
                    @ApiResponse(responseCode = "400", description = "Venta no encontrada o id invalido"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<VentaResponseDto> buscarId(
            @Parameter(description = "Id de la venta", example = "1") @PathVariable Long id){
        return ResponseEntity.ok(ventaService.buscarId(id));
    }

    //http://localhost:8080/api/venta/filtro?cliente=98&total=50000
    @Operation(
            summary = "Filtrar ventas por cliente y total",
            description = "Devuelve las ventas de un cliente cuyo total sea mayor al valor indicado"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Ventas que cumplen el filtro (puede venir vacia)"),
                    @ApiResponse(responseCode = "400", description = "Falta un parametro o tiene un valor invalido"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @GetMapping("/filtro")
    public ResponseEntity<List<VentaResponseDto>> filtrarClienteTotalMayorQue(
            @Parameter(description = "Id del cliente", example = "98") @RequestParam Long cliente,
            @Parameter(description = "Total minimo (se buscan ventas mayores a este valor)", example = "50000") @RequestParam BigDecimal total
    ){
        return ResponseEntity.ok(ventaService.filtrarClienteTotalMayorQue(cliente, total));
    }
}