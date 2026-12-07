package com.k4.codigoClase.controller;

import com.k4.codigoClase.dto.request.ActualizarVueltosVentaDto;
import com.k4.codigoClase.dto.request.VentaRequestDto;
import com.k4.codigoClase.dto.response.VentaResponseDto;
import com.k4.codigoClase.service.VentaService;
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

@Tag(name = "Ventas", description = "La gestion de ventas")
@RestController
//http://localhost:8080/api/venta
@RequestMapping("/api/venta")
@RequiredArgsConstructor
public class VentaController {

    private final VentaService ventaService;

    @Operation(
            summary = "Crear una venta nueva",
            description = "Crear una venta con total, cliente y vueltos"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "201", description = "Venta creada correctamente"),
                    @ApiResponse(responseCode = "400", description = "Informacion invalida"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @PostMapping
    public ResponseEntity<VentaResponseDto> crear(@Valid @RequestBody VentaRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.guardar(dto));
    }

    //http://localhost:8080/api/venta/1
    @Operation(
            summary = "Actualizar la venta",
            description = "Modifica los datos de una venta ya creada"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Venta actualizada correctamente"),
                    @ApiResponse(responseCode = "400", description = "Datos invalidos o venta no encontrada"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<VentaResponseDto> update(
            @Valid @RequestBody VentaRequestDto dto,
            @Parameter(description = "Id de la venta que se actualizara", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok().body(ventaService.actualizar(dto, id));
    }

    @Operation(
            summary = "Listar ventas",
            description = "Devuelve todas las ventas registradas"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Lista de ventas (puede estar vacia)"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @GetMapping
    public ResponseEntity<List<VentaResponseDto>> listar(){
        return ResponseEntity.ok(ventaService.listar());
    }

    @Operation(
            summary = "Buscar la venta por id",
            description = "Devuelve la venta especifica segun su id"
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

    @Operation(
            summary = "Eliminar una venta",
            description = "Elimina la venta solo si no tiene detalles de venta registrados"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "204", description = "Venta eliminada correctamente"),
                    @ApiResponse(responseCode = "400", description = "La venta no se encontro o tiene detalles registrados"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Id de la venta a eliminar", example = "1") @PathVariable Long id){
        ventaService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    //http://localhost:8080/api/venta/1/vueltos
    @Operation(
            summary = "Actualizar solo los vueltos de una venta",
            description = "Cambia unicamente los vueltos, el resto de datos de la venta se mantiene igual"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Vueltos actualizados correctamente"),
                    @ApiResponse(responseCode = "400", description = "Vueltos invalidos o venta no encontrada"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @PatchMapping("/{id}/vueltos")
    public ResponseEntity<VentaResponseDto> actualizarSoloVueltos(
            @Parameter(description = "Id de la venta", example = "1") @PathVariable Long id,
            @Valid @RequestBody ActualizarVueltosVentaDto dto
    ){
        return ResponseEntity.ok(ventaService.actualizarVueltos(id, dto.vueltos()));
    }

    //http://localhost:8080/api/venta/filtro?cliente=98&total=50000
    @Operation(
            summary = "Filtrar ventas por cliente y total",
            description = "Devuelve las ventas del cliente con total mayor al indicado, de la mas alta a la mas baja"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Lista de ventas filtradas (puede estar vacia)"),
                    @ApiResponse(responseCode = "400", description = "Parametros invalidos"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @GetMapping("/filtro")
    public ResponseEntity<List<VentaResponseDto>> filtrarClienteTotalMayorQue(
            @Parameter(description = "Id del cliente", example = "98") @RequestParam Long cliente,
            @Parameter(description = "Total minimo (se buscan ventas mayores a este valor)", example = "50000") @RequestParam BigDecimal total){
        return ResponseEntity.ok(ventaService.filtrarClienteTotalMayorQue(cliente, total));
    }
}
