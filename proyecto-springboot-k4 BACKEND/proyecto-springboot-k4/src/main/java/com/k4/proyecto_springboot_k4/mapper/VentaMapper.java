package com.k4.proyecto_springboot_k4.mapper;


import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_springboot_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_springboot_k4.model.Venta;
import org.springframework.stereotype.Component;

@Component

public class VentaMapper {



    //Dto a entidad
    public static Venta DtoToEntity(VentaRequestDto dto) {
        if(dto==null) return null;
        Venta v= new Venta();
        //Id no entra
        v.setCliente(dto.cliente());
        v.setTotal(dto.total());
        v.setVueltos(dto.vueltos());
        return v;
    }

    //Entidad a Dto
    public static VentaResponseDto EntityToDto(Venta venta) {
        if(venta==null) return null;
        return new VentaResponseDto(venta.getId(), venta.getTotal(), venta.getVueltos(), venta.getCliente());
    }

    public void updateEntityFromDto(VentaRequestDto dto, Venta v) {
        if(dto==null || v ==null) return;
        v.setId(dto.id());
        v.setCliente(dto.cliente());
        v.setTotal(dto.total());
        v.setVueltos(dto.vueltos());
    }

}
