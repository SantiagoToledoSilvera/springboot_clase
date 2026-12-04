package com.k4.proyecto_springboot_k4.controller;

import com.k4.proyecto_springboot_k4.dto.request.ActualizarNombreProductoDto;
import com.k4.proyecto_springboot_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_springboot_k4.service.ProductoService;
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

@Tag(name = "Productos", description = "Gestión de productos: crear, consultar, actualizar y eliminar")
@RestController //permite gestionar las solicitudes http.
//http://localhost:8080/api/producto
@RequestMapping("/api/producto")//url o el path que redirigirá a nuestra API.
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService productoService;

    @Operation(
            summary = "Crear un nuevo producto",
            description = "Crea un producto con nombre, marca, precio de compra, precio de venta y stock"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "201", description = "Producto creado correctamente"),
                    @ApiResponse(responseCode = "400", description = "Datos invalidos"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @PostMapping
    public ResponseEntity<ProductoResponseDto> crear(@Valid @RequestBody ProductoRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.guardar(dto));
    }

    //http://localhost:8080/api/producto/1
    @Operation(
            summary = "Actualizar un producto",
            description = "Reemplaza todos los datos del producto indicado por el id"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Producto actualizado correctamente"),
                    @ApiResponse(responseCode = "400", description = "Datos invalidos o producto no encontrado"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> update(
            @Valid @RequestBody ProductoRequestDto dto,
            @Parameter(description = "Id del producto a actualizar", example = "1") @PathVariable Long id){
        return ResponseEntity.ok().body(productoService.actualizar(dto, id));
    }

    @Operation(
            summary = "Listar productos",
            description = "Devuelve todos los productos registrados"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Lista de productos (puede venir vacia)"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @GetMapping
    public ResponseEntity<List<ProductoResponseDto>> listar(){
        return ResponseEntity.ok(productoService.listar());
    }

    @Operation(
            summary = "Buscar producto por id",
            description = "Devuelve un producto especifico segun su id"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Producto encontrado"),
                    @ApiResponse(responseCode = "400", description = "Producto no encontrado o id invalido"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> buscarId(
            @Parameter(description = "Id del producto", example = "1") @PathVariable Long id){
        return ResponseEntity.ok(productoService.buscarId(id));
    }

    @Operation(
            summary = "Eliminar un producto",
            description = "Elimina el producto solo si no esta registrado en ningun detalle de venta"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "204", description = "Producto eliminado correctamente"),
                    @ApiResponse(responseCode = "400", description = "Producto no encontrado o ya existe en un detalle de venta"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Id del producto a eliminar", example = "1") @PathVariable Long id){
        productoService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    //http://localhost:8080/api/producto/1/nombre
    @Operation(
            summary = "Actualizar solo el nombre de un producto",
            description = "Cambia unicamente el nombre, el resto de datos del producto se mantiene igual"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Nombre actualizado correctamente"),
                    @ApiResponse(responseCode = "400", description = "Nombre invalido o producto no encontrado"),
                    @ApiResponse(responseCode = "403", description = "Token ausente, invalido o vencido"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")
            }
    )
    @PatchMapping("/{id}/nombre")
    public ResponseEntity<ProductoResponseDto> actualizarSoloNombre(
            @Parameter(description = "Id del producto", example = "1") @PathVariable Long id,
            @Valid @RequestBody ActualizarNombreProductoDto dto
    ){
        return ResponseEntity.ok(productoService.actualizarNombre(id, dto.nombre()));
    }
}