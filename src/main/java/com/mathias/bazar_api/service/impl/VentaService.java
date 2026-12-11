package com.mathias.bazar_api.service.impl;

import com.mathias.bazar_api.dto.venta.DetalleVentaRequestDTO;
import com.mathias.bazar_api.dto.venta.VentaRequestDTO;
import com.mathias.bazar_api.dto.venta.VentaResponseDTO;
import com.mathias.bazar_api.mapper.VentaMapper;
import com.mathias.bazar_api.model.Cliente;
import com.mathias.bazar_api.model.DetalleVenta;
import com.mathias.bazar_api.model.Producto;
import com.mathias.bazar_api.model.Venta;
import com.mathias.bazar_api.repository.IClienteRepository;
import com.mathias.bazar_api.repository.IProductoRepository;
import com.mathias.bazar_api.repository.IVentaRepository;
import com.mathias.bazar_api.service.IVentaService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService implements IVentaService {

    private final IVentaRepository ventaRepository;
    private final IClienteRepository clienteRepository;
    private final IProductoRepository productoRepository;

    public VentaService(IVentaRepository ventaRepository, IClienteRepository clienteRepository, IProductoRepository productoRepository) {
        this.ventaRepository = ventaRepository;
        this.clienteRepository = clienteRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    @Transactional
    public VentaResponseDTO crearVenta(VentaRequestDTO ventaRequestDTO) {
        Venta venta = new Venta();
        venta.setFechaVenta(LocalDate.now());
        venta.setCliente(buscarCliente(ventaRequestDTO.getIdCliente()));

        List<DetalleVenta> listaDetalleVenta = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        for (DetalleVentaRequestDTO detalleVentaRequestDTO : ventaRequestDTO.getDetalles()) {
            Producto producto = buscarProducto(detalleVentaRequestDTO.getIdProducto());

            if (producto.getCantidadDisponible() < detalleVentaRequestDTO.getCantidad()) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock insuficiente para el producto: " + producto.getNombre());
            }
            producto.setCantidadDisponible(producto.getCantidadDisponible() - detalleVentaRequestDTO.getCantidad());

            DetalleVenta detalleVenta = new DetalleVenta();
            detalleVenta.setVenta(venta);
            detalleVenta.setProducto(producto);
            detalleVenta.setCantidad(detalleVentaRequestDTO.getCantidad());
            detalleVenta.setPrecioUnitario(producto.getPrecioUnitario());
            listaDetalleVenta.add(detalleVenta);

            total = total.add(detalleVenta.getPrecioUnitario().multiply(BigDecimal.valueOf(detalleVenta.getCantidad())));
        }

        venta.setListaDetalleVenta(listaDetalleVenta);
        venta.setTotalVenta(total);

        return VentaMapper.toDTO(ventaRepository.save(venta));
    }

    private Producto buscarProducto(Long idProducto) {
        return productoRepository.findById(idProducto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado: " + idProducto));
    }

    private Cliente buscarCliente(Long idCliente) {
        return clienteRepository.findById(idCliente)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado: " + idCliente));
    }

}