package com.mathias.bazar_api.service.impl;

import com.mathias.bazar_api.dto.producto.ProductoRequestDTO;
import com.mathias.bazar_api.dto.producto.ProductoResponseDTO;
import com.mathias.bazar_api.mapper.ProductoMapper;
import com.mathias.bazar_api.model.Producto;
import com.mathias.bazar_api.repository.IProductoRepository;
import com.mathias.bazar_api.service.IProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductoService implements IProductoService {

    private final IProductoRepository productoRepository;

    public ProductoService(IProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public ProductoResponseDTO crearProducto(ProductoRequestDTO productoRequestDTO) {
        Producto producto = productoRepository.save(ProductoMapper.toEntity(productoRequestDTO));
        return ProductoMapper.toDTO(producto);
    }

    @Override
    public List<ProductoResponseDTO> listarProductos() {
        return productoRepository.findAll().stream().map(ProductoMapper::toDTO).toList();
    }

    @Override
    public List<ProductoResponseDTO> listarProductosFaltantes() {
        return productoRepository.findAll().stream().filter(producto -> producto.getCantidadDisponible() < 5).map(ProductoMapper::toDTO).toList();
    }

    @Override
    public ProductoResponseDTO buscarProductoPorId(Long id) {
        return productoRepository.findById(id).map(ProductoMapper::toDTO).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado: " + id));
    }

    @Override
    public ProductoResponseDTO editarProductoPorId(Long id, ProductoRequestDTO productoRequestDTO) {
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado: " + id));

        producto.setNombre(productoRequestDTO.getNombre());
        producto.setMarca(productoRequestDTO.getMarca());
        producto.setPrecioUnitario(productoRequestDTO.getPrecioUnitario());
        producto.setCantidadDisponible(productoRequestDTO.getCantidadDisponible());

        return ProductoMapper.toDTO(productoRepository.save(producto));
    }

    @Override
    public void eliminarProductoPorId(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado: " + id);
        }

        productoRepository.deleteById(id);
    }

}