package com.mathias.bazar_api.mapper.producto;

import com.mathias.bazar_api.dto.producto.ProductoRequestDTO;
import com.mathias.bazar_api.dto.producto.ProductoResponseDTO;
import com.mathias.bazar_api.model.Producto;

public class Mapper {

    public static Producto toEntity(ProductoRequestDTO productoRequestDTO) {
        Producto producto = new Producto();
        producto.setNombre(productoRequestDTO.getNombre());
        producto.setMarca(productoRequestDTO.getMarca());
        producto.setCosto(productoRequestDTO.getCosto());
        producto.setCantidadDisponible(productoRequestDTO.getCantidadDisponible());
        return producto;
    }

    public static ProductoResponseDTO toDTO(Producto producto) {
        ProductoResponseDTO productoResponseDTO = new ProductoResponseDTO();
        productoResponseDTO.setCodigoProducto(producto.getCodigoProducto());
        productoResponseDTO.setNombre(producto.getNombre());
        productoResponseDTO.setMarca(producto.getMarca());
        productoResponseDTO.setCosto(producto.getCosto());
        productoResponseDTO.setCantidadDisponible(producto.getCantidadDisponible());
        return productoResponseDTO;
    }

}