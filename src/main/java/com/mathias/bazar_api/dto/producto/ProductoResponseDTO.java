package com.mathias.bazar_api.dto.producto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class ProductoResponseDTO {

    private Long codigoProducto;

    private String nombre;

    private String marca;

    private BigDecimal costo;

    private Integer cantidadDisponible;

}