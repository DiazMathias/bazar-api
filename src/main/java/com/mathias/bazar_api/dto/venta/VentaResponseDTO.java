package com.mathias.bazar_api.dto.venta;

import com.mathias.bazar_api.dto.cliente.ClienteResponseDTO;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class VentaResponseDTO {

    private Long idVenta;

    private LocalDate fechaVenta;

    private BigDecimal totalVenta;

    private ClienteResponseDTO cliente;

    private List<DetalleVentaResponseDTO> detalles;

}
