package com.mathias.bazar_api.mapper;

import com.mathias.bazar_api.dto.venta.DetalleVentaResponseDTO;
import com.mathias.bazar_api.dto.venta.VentaResponseDTO;
import com.mathias.bazar_api.model.DetalleVenta;
import com.mathias.bazar_api.model.Venta;

import java.math.BigDecimal;

public class VentaMapper {

    public static VentaResponseDTO toDTO(Venta venta) {
        VentaResponseDTO ventaResponseDTO = new VentaResponseDTO();
        ventaResponseDTO.setIdVenta(venta.getIdVenta());
        ventaResponseDTO.setFechaVenta(venta.getFechaVenta());
        ventaResponseDTO.setTotalVenta(venta.getTotalVenta());
        ventaResponseDTO.setCliente(ClienteMapper.toDTO(venta.getCliente()));
        ventaResponseDTO.setDetalles(venta.getListaDetalleVenta().stream()
                .map(VentaMapper::toDTO)
                .toList());
        return ventaResponseDTO;
    }

    private static DetalleVentaResponseDTO toDTO(DetalleVenta detalle) {
        DetalleVentaResponseDTO detalleResponseDTO = new DetalleVentaResponseDTO();
        detalleResponseDTO.setIdProducto(detalle.getProducto().getIdProducto());
        detalleResponseDTO.setNombreProducto(detalle.getProducto().getNombre());
        detalleResponseDTO.setCantidad(detalle.getCantidad());
        detalleResponseDTO.setPrecioUnitario(detalle.getPrecioUnitario());
        detalleResponseDTO.setSubtotal(detalle.getPrecioUnitario().multiply(BigDecimal.valueOf(detalle.getCantidad())));
        return detalleResponseDTO;
    }

}