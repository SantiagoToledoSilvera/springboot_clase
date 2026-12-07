package com.k4.codigoClase.mapper;

import com.k4.codigoClase.dto.request.VentaRequestDto;
import com.k4.codigoClase.dto.response.VentaResponseDto;
import com.k4.codigoClase.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class VentaMapper {

    // DTO A ENTIDAD (el id no entra, lo genera la base de datos)
    public Venta dtoToEntity(VentaRequestDto dto) {
        if (dto == null) return null;
        Venta v = new Venta();
        v.setTotal(dto.total());
        v.setCliente(dto.cliente());
        v.setVueltos(dto.vueltos());
        return v;
    }

    // ENTIDAD A DTO
    public VentaResponseDto entityToDto(Venta venta) {
        if (venta == null) return null;
        return new VentaResponseDto(venta.getId(), venta.getTotal(),
                venta.getCliente(), venta.getVueltos());
    }

    // Actualiza la entidad ya existente (el id se conserva)
    public void updateEntityFromDto(VentaRequestDto dto, Venta venta) {
        if (dto == null || venta == null) return;
        venta.setTotal(dto.total());
        venta.setCliente(dto.cliente());
        venta.setVueltos(dto.vueltos());
    }
}
