package com.mathias.bazar_api.service;

import com.mathias.bazar_api.dto.venta.DetalleVentaResponseDTO;
import com.mathias.bazar_api.dto.venta.VentaRequestDTO;
import com.mathias.bazar_api.dto.venta.VentaResponseDTO;

import java.util.List;

public interface IVentaService {

    VentaResponseDTO crearVenta(VentaRequestDTO ventaRequestDTO);

    List<VentaResponseDTO> listarVentas();

    List<DetalleVentaResponseDTO> listarDetalleVentaPorId(Long id);

    VentaResponseDTO buscarVentaPorId(Long id);

    VentaResponseDTO editarVentaPorId(Long id, VentaRequestDTO ventaRequestDTO);

    void eliminarVentaPorId(Long id);

}
