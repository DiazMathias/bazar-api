package com.mathias.bazar_api.service.impl;

import com.mathias.bazar_api.dto.venta.DetalleVentaRequestDTO;
import com.mathias.bazar_api.dto.venta.DetalleVentaResponseDTO;
import com.mathias.bazar_api.dto.venta.ResumenVentasDiaResponseDTO;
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

        BigDecimal total = BigDecimal.ZERO;
        for (DetalleVentaRequestDTO item : ventaRequestDTO.getDetalles()) {
            DetalleVenta detalle = crearDetalle(venta, item);
            venta.getListaDetalleVenta().add(detalle);
            total = total.add(detalle.calcularSubtotal());
        }
        venta.setTotalVenta(total);

        return VentaMapper.toDTO(ventaRepository.save(venta));
    }

    @Override
    public List<VentaResponseDTO> listarVentas() {
        return ventaRepository.findAll().stream().map(VentaMapper::toDTO).toList();
    }

    @Override
    public List<DetalleVentaResponseDTO> listarDetalleVentaPorId(Long id) {
        Venta venta = ventaRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Venta no encontrada: " + id));
        return venta.getListaDetalleVenta().stream().map(VentaMapper::toDTO).toList();
    }

    @Override
    public VentaResponseDTO buscarVentaPorId(Long id) {
        return ventaRepository.findById(id).map(VentaMapper::toDTO).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Venta no encontrada: " + id));
    }

    @Override
    public ResumenVentasDiaResponseDTO obtenerResumenVentasPorFecha(LocalDate fechaVenta) {
        List<Venta> ventas = ventaRepository.findByFechaVenta(fechaVenta);

        BigDecimal montoTotal = BigDecimal.ZERO;
        for (Venta venta : ventas) {
            montoTotal = montoTotal.add(venta.getTotalVenta());
        }

        return new ResumenVentasDiaResponseDTO(fechaVenta, montoTotal, ventas.size());
    }

    @Override
    @Transactional
    public VentaResponseDTO editarVentaPorId(Long id, VentaRequestDTO ventaRequestDTO) {
        Venta venta = ventaRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Venta no encontrada: " + id));

        for (DetalleVenta detalle : venta.getListaDetalleVenta()) {
            Producto producto = detalle.getProducto();
            producto.setCantidadDisponible(producto.getCantidadDisponible() + detalle.getCantidad());
        }
        venta.getListaDetalleVenta().clear();

        venta.setCliente(buscarCliente(ventaRequestDTO.getIdCliente()));

        BigDecimal total = BigDecimal.ZERO;
        for (DetalleVentaRequestDTO item : ventaRequestDTO.getDetalles()) {
            DetalleVenta detalle = crearDetalle(venta, item);
            venta.getListaDetalleVenta().add(detalle);
            total = total.add(detalle.calcularSubtotal());
        }
        venta.setTotalVenta(total);

        return VentaMapper.toDTO(ventaRepository.save(venta));
    }

    @Override
    public void eliminarVentaPorId(Long id) {
        if (!ventaRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Venta no encontrada: " + id);
        }

        ventaRepository.deleteById(id);
    }

    private DetalleVenta crearDetalle(Venta venta, DetalleVentaRequestDTO item) {
        Producto producto = buscarProducto(item.getIdProducto());
        descontarStock(producto, item.getCantidad());

        DetalleVenta detalle = new DetalleVenta();
        detalle.setVenta(venta);
        detalle.setProducto(producto);
        detalle.setCantidad(item.getCantidad());
        detalle.setPrecioUnitario(producto.getPrecioUnitario());
        return detalle;
    }

    private void descontarStock(Producto producto, Integer cantidad) {
        if (producto.getCantidadDisponible() < cantidad) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock insuficiente para el producto: " + producto.getNombre());
        }

        producto.setCantidadDisponible(producto.getCantidadDisponible() - cantidad);
    }

    private Producto buscarProducto(Long idProducto) {
        return productoRepository.findById(idProducto).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado: " + idProducto));
    }

    private Cliente buscarCliente(Long idCliente) {
        return clienteRepository.findById(idCliente).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado: " + idCliente));
    }

}