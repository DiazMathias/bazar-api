package com.mathias.bazar_api.controller;

import com.mathias.bazar_api.dto.cliente.ClienteRequestDTO;
import com.mathias.bazar_api.dto.cliente.ClienteResponseDTO;
import com.mathias.bazar_api.service.IClienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ClienteController {

    private final IClienteService clienteService;

    public ClienteController(IClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping("/clientes")
    public ResponseEntity<ClienteResponseDTO> crearCliente(@RequestBody @Valid ClienteRequestDTO clienteRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.crearCliente(clienteRequestDTO));
    }

    @GetMapping("/clientes")
    public ResponseEntity<List<ClienteResponseDTO>> listarClientes(){
        return ResponseEntity.status(HttpStatus.OK).body(clienteService.listarClientes());
    }

}