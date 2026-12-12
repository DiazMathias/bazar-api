package com.mathias.bazar_api.controller;

import com.mathias.bazar_api.dto.producto.ProductoRequestDTO;
import com.mathias.bazar_api.dto.producto.ProductoResponseDTO;
import com.mathias.bazar_api.service.IProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductoController {

    private final IProductoService productoService;

    public ProductoController(IProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping("/productos")
    public ResponseEntity<ProductoResponseDTO> crearProducto(@RequestBody @Valid ProductoRequestDTO productoRequestDTO) {
        ProductoResponseDTO productoResponseDTO = productoService.crearProducto(productoRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoResponseDTO);
    }

    @GetMapping("/productos")
    public ResponseEntity<List<ProductoResponseDTO>> listarProductos() {
        List<ProductoResponseDTO> listaProductosResponseDTO = productoService.listarProductos();
        return ResponseEntity.status(HttpStatus.OK).body(listaProductosResponseDTO);
    }

    @GetMapping("/productos/falta_stock")
    public ResponseEntity<List<ProductoResponseDTO>> listarProductosFaltantes() {
        List<ProductoResponseDTO> listaProductosResponseDTO = productoService.listarProductosFaltantes();
        return ResponseEntity.status(HttpStatus.OK).body(listaProductosResponseDTO);
    }

    @GetMapping("/productos/{id}")
    public ResponseEntity<ProductoResponseDTO> buscarProductoPorId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(productoService.buscarProductoPorId(id));
    }

    @PutMapping("/productos/{id}")
    public ResponseEntity<ProductoResponseDTO> editarProductoPorId(@PathVariable Long id, @RequestBody @Valid ProductoRequestDTO productoRequestDTO) {
        return ResponseEntity.status(HttpStatus.OK).body(productoService.editarProductoPorId(id, productoRequestDTO));
    }

    @DeleteMapping("/productos/{id}")
    public ResponseEntity<Void> eliminarProductoPorId(@PathVariable Long id) {
        productoService.eliminarProductoPorId(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

}