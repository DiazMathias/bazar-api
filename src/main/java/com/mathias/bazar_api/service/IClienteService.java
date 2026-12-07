package com.mathias.bazar_api.service;

import com.mathias.bazar_api.dto.cliente.ClienteRequestDTO;
import com.mathias.bazar_api.dto.cliente.ClienteResponseDTO;

public interface IClienteService {

       ClienteResponseDTO crearCliente(ClienteRequestDTO clienteRequestDTO);

}