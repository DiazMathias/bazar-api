package com.mathias.bazar_api.service;

import com.mathias.bazar_api.dto.producto.ProductoRequestDTO;
import com.mathias.bazar_api.dto.producto.ProductoResponseDTO;

import java.util.List;

public interface IProductoService {

    ProductoResponseDTO crearProducto(ProductoRequestDTO productoRequestDTO);

    List<ProductoResponseDTO> listarProductos();

    List<ProductoResponseDTO> listarProductosFaltantes();

    ProductoResponseDTO buscarProductoPorId(Long id);

    ProductoResponseDTO editarProductoPorId(Long id, ProductoRequestDTO productoRequestDTO);

    void eliminarProductoPorId(Long id);

}