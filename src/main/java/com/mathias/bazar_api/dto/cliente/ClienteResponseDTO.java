package com.mathias.bazar_api.dto.cliente;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ClienteResponseDTO {

    private Long idCliente;

    private String nombre;

    private String apellido;

    private String dni;

}