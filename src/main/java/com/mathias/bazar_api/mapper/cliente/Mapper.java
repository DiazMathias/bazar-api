package com.mathias.bazar_api.mapper.cliente;

import com.mathias.bazar_api.dto.cliente.ClienteRequestDTO;
import com.mathias.bazar_api.dto.cliente.ClienteResponseDTO;
import com.mathias.bazar_api.model.Cliente;

public class Mapper {

    public static Cliente toEntity(ClienteRequestDTO clienteRequestDTO) {
        Cliente cliente = new Cliente();
        cliente.setNombre(clienteRequestDTO.getNombre());
        cliente.setApellido(clienteRequestDTO.getApellido());
        cliente.setDni(clienteRequestDTO.getDni());
        return cliente;
    }

    public static ClienteResponseDTO toDTO(Cliente cliente) {
        ClienteResponseDTO clienteResponseDTO = new ClienteResponseDTO();
        clienteResponseDTO.setIdCliente(cliente.getIdCliente());
        clienteResponseDTO.setNombre(cliente.getNombre());
        clienteResponseDTO.setApellido(cliente.getApellido());
        clienteResponseDTO.setDni(cliente.getDni());
        return clienteResponseDTO;
    }

}