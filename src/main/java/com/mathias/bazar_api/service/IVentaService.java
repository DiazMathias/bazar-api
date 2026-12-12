package com.mathias.bazar_api.service;

import com.mathias.bazar_api.dto.venta.VentaRequestDTO;
import com.mathias.bazar_api.dto.venta.VentaResponseDTO;

public interface IVentaService {

    VentaResponseDTO crearVenta(VentaRequestDTO ventaRequestDTO);

    VentaResponseDTO buscarVentaPorId(Long id);

    void eliminarVentaPorId(Long id);

}
