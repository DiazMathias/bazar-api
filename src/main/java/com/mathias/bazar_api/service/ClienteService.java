package com.mathias.bazar_api.service;

import com.mathias.bazar_api.dto.cliente.ClienteRequestDTO;
import com.mathias.bazar_api.dto.cliente.ClienteResponseDTO;
import com.mathias.bazar_api.mapper.cliente.Mapper;
import com.mathias.bazar_api.model.Cliente;
import com.mathias.bazar_api.repository.IClienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ClienteService implements IClienteService {

    private final IClienteRepository clienteRepository;

    public ClienteService(IClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public ClienteResponseDTO crearCliente(ClienteRequestDTO clienteRequestDTO) {
        if (clienteRepository.existsByDni(clienteRequestDTO.getDni())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un cliente con ese DNI");
        }

        Cliente cliente = clienteRepository.save(Mapper.toEntity(clienteRequestDTO));
        return Mapper.toDTO(cliente);
    }

    @Override
    public List<ClienteResponseDTO> listarClientes() {
        return clienteRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    @Override
    public ClienteResponseDTO buscarClientePorId(Long id) {
        return clienteRepository.findById(id)
                .map(Mapper::toDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado: " + id));
    }

    @Override
    public ClienteResponseDTO editarClientePorId(Long id, ClienteRequestDTO clienteRequestDTO) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado: " + id));

        if (clienteRepository.existsByDniAndIdClienteNot(clienteRequestDTO.getDni(), id))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un cliente con ese DNI");

        cliente.setNombre(clienteRequestDTO.getNombre());
        cliente.setApellido(clienteRequestDTO.getApellido());
        cliente.setDni(clienteRequestDTO.getDni());

        return Mapper.toDTO(clienteRepository.save(cliente));
    }

    @Override
    public void eliminarClientePorId(Long id) {
        if (!clienteRepository.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado: " + id);

        clienteRepository.deleteById(id);
    }

}