package com.mathias.bazar_api.controller;

import com.mathias.bazar_api.dto.producto.ProductoRequestDTO;
import com.mathias.bazar_api.dto.producto.ProductoResponseDTO;
import com.mathias.bazar_api.service.IProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductoController {

    private final IProductoService productoService;

    public ProductoController(IProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping("/productos/crear")
    public ResponseEntity<ProductoResponseDTO> crearProducto(@RequestBody @Valid ProductoRequestDTO productoRequestDTO) {
        ProductoResponseDTO productoResponseDTO = productoService.crearProducto(productoRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoResponseDTO);
    }

}