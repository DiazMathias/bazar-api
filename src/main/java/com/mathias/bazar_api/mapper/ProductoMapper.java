package com.mathias.bazar_api.mapper;

import com.mathias.bazar_api.dto.producto.ProductoRequestDTO;
import com.mathias.bazar_api.dto.producto.ProductoResponseDTO;
import com.mathias.bazar_api.model.Producto;

public class ProductoMapper {

    public static Producto toEntity(ProductoRequestDTO productoRequestDTO) {
        Producto producto = new Producto();
        producto.setNombre(productoRequestDTO.getNombre());
        producto.setMarca(productoRequestDTO.getMarca());
        producto.setPrecioUnitario(productoRequestDTO.getPrecioUnitario());
        producto.setCantidadDisponible(productoRequestDTO.getCantidadDisponible());
        return producto;
    }

    public static ProductoResponseDTO toDTO(Producto producto) {
        ProductoResponseDTO productoResponseDTO = new ProductoResponseDTO();
        productoResponseDTO.setIdProducto(producto.getIdProducto());
        productoResponseDTO.setNombre(producto.getNombre());
        productoResponseDTO.setMarca(producto.getMarca());
        productoResponseDTO.setPrecioUnitario(producto.getPrecioUnitario());
        productoResponseDTO.setCantidadDisponible(producto.getCantidadDisponible());
        return productoResponseDTO;
    }

}