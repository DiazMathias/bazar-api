package com.mathias.bazar_api.dto.venta;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class VentaRequestDTO {

    @NotNull
    private Long idCliente;

    @NotEmpty
    @Valid
    private List<DetalleVentaRequestDTO> detalles;

}
