package com.mathias.bazar_api.service;

import com.mathias.bazar_api.dto.venta.DetalleVentaResponseDTO;
import com.mathias.bazar_api.dto.venta.ResumenVentasDiaResponseDTO;
import com.mathias.bazar_api.dto.venta.VentaRequestDTO;
import com.mathias.bazar_api.dto.venta.VentaResponseDTO;

import java.time.LocalDate;
import java.util.List;

public interface IVentaService {

    VentaResponseDTO crearVenta(VentaRequestDTO ventaRequestDTO);

    List<VentaResponseDTO> listarVentas();

    List<DetalleVentaResponseDTO> listarDetalleVentaPorId(Long id);

    VentaResponseDTO buscarVentaPorId(Long id);

    ResumenVentasDiaResponseDTO obtenerResumenVentasPorFecha(LocalDate fechaVenta);

    VentaResponseDTO editarVentaPorId(Long id, VentaRequestDTO ventaRequestDTO);

    void eliminarVentaPorId(Long id);

}
