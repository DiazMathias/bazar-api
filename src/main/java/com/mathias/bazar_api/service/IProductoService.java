package com.mathias.bazar_api.service;

import com.mathias.bazar_api.dto.producto.ProductoRequestDTO;
import com.mathias.bazar_api.dto.producto.ProductoResponseDTO;

public interface IProductoService {

    ProductoResponseDTO crearProducto(ProductoRequestDTO productoRequestDTO);

}