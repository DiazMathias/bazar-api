package com.mathias.bazar_api.dto.venta;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DetalleVentaRequestDTO {

    @NotNull
    private Long idProducto;

    @NotNull
    @Positive
    private Integer cantidad;

}
