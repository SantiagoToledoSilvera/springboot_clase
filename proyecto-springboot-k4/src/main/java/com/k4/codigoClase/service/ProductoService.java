package com.k4.codigoClase.service;

import com.k4.codigoClase.dto.request.ProductoRequestDto;
import com.k4.codigoClase.dto.response.ProductoResponseDto;

import java.math.BigDecimal;
import java.util.List;

public interface ProductoService {

    ProductoResponseDto guardar(ProductoRequestDto dto);

    ProductoResponseDto actualizar(ProductoRequestDto dto, Long id);

    List<ProductoResponseDto> listar();

    ProductoResponseDto buscarId(Long id);

    void eliminar(Long id);

    List<ProductoResponseDto> filtrarPrecioCompraMayorQue(BigDecimal precio);

    List<ProductoResponseDto> filtrarNombrePrecioVentaMarca(String nombre, BigDecimal precio, String marca);

    ProductoResponseDto actualizarNombre(Long id, String nombre);

}
