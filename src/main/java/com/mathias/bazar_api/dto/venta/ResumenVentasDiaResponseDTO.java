package com.mathias.bazar_api.dto.venta;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResumenVentasDiaResponseDTO {

    private LocalDate fechaVenta;

    private BigDecimal montoTotal;

    private Integer cantidadVentas;

}
