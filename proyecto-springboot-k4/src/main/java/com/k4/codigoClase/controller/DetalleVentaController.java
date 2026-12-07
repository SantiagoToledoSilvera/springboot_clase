package com.k4.codigoClase.controller;

import com.k4.codigoClase.dto.request.DetalleVentaRequestDto;
import com.k4.codigoClase.dto.response.DetalleVentaResponseDto;
import com.k4.codigoClase.service.DetalleVentaService;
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

@Tag(name = "Detalle de venta", description = "La gestion de los detalles de cada venta")
@RestController
//http://localhost:8080/api/detalle-venta
@RequestMapping("/api/detalle-venta")
@RequiredArgsConstructor
public class DetalleVentaController {

    private final DetalleVentaService detalleVentaService;

    @Operation(
            summary = "Crear un detalle de venta",
            description = "Registra un producto dentro de una venta y descuenta las unidades del stock"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "201", description = "Detalle creado correctamente"),
                    @ApiResponse(responseCode = "400", description = "Datos invalidos, producto o venta inexistente, o stock insuficiente"),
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
            description = "Modifica el detalle, devuelve el stock anterior y descuenta el nuevo"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Detalle actualizado correctamente"),
                    @ApiResponse(responseCode = "400", description = "Datos invalidos, detalle no encontrado o stock insuficiente"),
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
            description = "Devuelve todos los detalles registrados, con su producto y su venta"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Lista de detalles (puede estar vacia)"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @GetMapping
    public ResponseEntity<List<DetalleVentaResponseDto>> listar(){
        return ResponseEntity.ok(detalleVentaService.listar());
    }

    @Operation(
            summary = "Buscar detalle por id",
            description = "Devuelve un detalle especifico segun su id"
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

    //http://localhost:8080/api/detalle-venta/venta/5
    @Operation(
            summary = "Listar los detalles de una venta",
            description = "Devuelve todos los detalles que pertenecen a la venta indicada"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Lista de detalles de la venta (puede estar vacia)"),
                    @ApiResponse(responseCode = "400", description = "Venta no encontrada"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @GetMapping("/venta/{ventaId}")
    public ResponseEntity<List<DetalleVentaResponseDto>> listarPorVenta(
            @Parameter(description = "Id de la venta", example = "5") @PathVariable Long ventaId){
        return ResponseEntity.ok(detalleVentaService.listarPorVenta(ventaId));
    }

    @Operation(
            summary = "Eliminar un detalle de venta",
            description = "Elimina el detalle y devuelve las unidades al stock del producto"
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
