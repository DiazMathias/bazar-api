package com.mathias.bazar_api.service;

import com.mathias.bazar_api.dto.cliente.ClienteRequestDTO;
import com.mathias.bazar_api.dto.cliente.ClienteResponseDTO;

import java.util.List;

public interface IClienteService {

       ClienteResponseDTO crearCliente(ClienteRequestDTO clienteRequestDTO);

       List<ClienteResponseDTO> listarClientes();

       ClienteResponseDTO buscarClientePorId(Long id);

       ClienteResponseDTO editarClientePorId(Long id, ClienteRequestDTO clienteRequestDTO);

       void eliminarClientePorId(Long id);

}