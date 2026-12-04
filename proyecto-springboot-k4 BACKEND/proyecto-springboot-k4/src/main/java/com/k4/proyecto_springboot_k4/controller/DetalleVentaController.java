package com.k4.proyecto_springboot_k4.controller;

import com.k4.proyecto_springboot_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_springboot_k4.service.DetalleVentaService;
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

import java.util.List;

@Tag(name = "Detalles de venta", description = "Productos vendidos dentro de cada venta")
@RestController //permite gestionar las solicitudes http.
//http://localhost:8080/api/detalle-venta
@RequestMapping("/api/detalle-venta")//url o el path que redirigirá a nuestra API.
@RequiredArgsConstructor
public class DetalleVentaController {
    private final DetalleVentaService detalleVentaService;

    @Operation(
            summary = "Registrar un detalle de venta",
            description = "Asocia un producto a una venta indicando la cantidad y el subtotal"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "201", description = "Detalle creado correctamente"),
                    @ApiResponse(responseCode = "400", description = "Datos invalidos, producto o venta no encontrados"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @PostMapping
    public ResponseEntity<DetalleVentaResponseDto> crear(@Valid @RequestBody DetalleVentaRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(detalleVentaService.guardar(dto));
    }

    //http://localhost:8080/api/detalle-venta/1
    @Operation(
            summary = "Actualizar un detalle de venta",
            description = "Reemplaza la cantidad, el subtotal, el producto y la venta del detalle indicado"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Detalle actualizado correctamente"),
                    @ApiResponse(responseCode = "400", description = "Datos invalidos o detalle, producto o venta no encontrados"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<DetalleVentaResponseDto> update(
            @Valid @RequestBody DetalleVentaRequestDto dto,
            @Parameter(description = "Id del detalle a actualizar", example = "1") @PathVariable Long id){
        return ResponseEntity.ok().body(detalleVentaService.actualizar(dto, id));
    }

    @Operation(
            summary = "Listar detalles de venta",
            description = "Devuelve todos los detalles con la informacion del producto y de la venta"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Lista de detalles (puede venir vacia)"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @GetMapping
    public ResponseEntity<List<DetalleVentaResponseDto>> listar(){
        return ResponseEntity.ok(detalleVentaService.listar());
    }

    @Operation(
            summary = "Buscar detalle de venta por id",
            description = "Devuelve un detalle especifico con su producto y su venta"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Detalle encontrado"),
                    @ApiResponse(responseCode = "400", description = "Detalle no encontrado o id invalido"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<DetalleVentaResponseDto> buscarId(
            @Parameter(description = "Id del detalle", example = "1") @PathVariable Long id){
        return ResponseEntity.ok(detalleVentaService.buscarId(id));
    }

    @Operation(
            summary = "Eliminar un detalle de venta",
            description = "Elimina el detalle indicado por el id"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "204", description = "Detalle eliminado correctamente"),
                    @ApiResponse(responseCode = "400", description = "Detalle no encontrado"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Id del detalle a eliminar", example = "1") @PathVariable Long id){
        detalleVentaService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}