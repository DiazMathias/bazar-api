package com.mathias.bazar_api.dto.producto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProductoRequestDTO {

    @NotBlank
    private String nombre;

    @NotBlank
    private String marca;

    @NotNull
    @PositiveOrZero
    private Double costo;

    @NotNull
    @PositiveOrZero
    private Double cantidadDisponible;

}