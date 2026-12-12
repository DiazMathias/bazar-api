package com.mathias.bazar_api.controller;

import com.mathias.bazar_api.dto.venta.DetalleVentaResponseDTO;
import com.mathias.bazar_api.dto.venta.ResumenVentasDiaResponseDTO;
import com.mathias.bazar_api.dto.venta.VentaRequestDTO;
import com.mathias.bazar_api.dto.venta.VentaResponseDTO;
import com.mathias.bazar_api.service.IVentaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
public class VentaController {

    private final IVentaService ventaService;

    public VentaController(IVentaService ventaService) {
        this.ventaService = ventaService;
    }

    @PostMapping("/ventas")
    public ResponseEntity<VentaResponseDTO> crearVenta(@RequestBody @Valid VentaRequestDTO ventaRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.crearVenta(ventaRequestDTO));
    }

    @GetMapping("/ventas")
    public ResponseEntity<List<VentaResponseDTO>> listarVentas() {
        return ResponseEntity.status(HttpStatus.OK).body(ventaService.listarVentas());
    }

    @GetMapping("/ventas/productos/{id}")
    public ResponseEntity<List<DetalleVentaResponseDTO>> listarDetalleVentaPorId(@PathVariable Long id) {
        List<DetalleVentaResponseDTO> listaDetallesVentaDTO = ventaService.listarDetalleVentaPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(listaDetallesVentaDTO);
    }

    @GetMapping("/ventas/{id:\\d+}")
    public ResponseEntity<VentaResponseDTO> buscarVentaPorId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(ventaService.buscarVentaPorId(id));
    }

    @GetMapping("/ventas/{fechaVenta:\\d{4}-\\d{2}-\\d{2}}")
    public ResponseEntity<ResumenVentasDiaResponseDTO> obtenerResumenVentasPorFecha(@PathVariable LocalDate fechaVenta) {
        return ResponseEntity.status(HttpStatus.OK).body(ventaService.obtenerResumenVentasPorFecha(fechaVenta));
    }

    @PutMapping("/ventas/{id}")
    public ResponseEntity<VentaResponseDTO> editarVentaPorId(@PathVariable Long id, @RequestBody @Valid VentaRequestDTO ventaRequestDTO) {
        return ResponseEntity.status(HttpStatus.OK).body(ventaService.editarVentaPorId(id, ventaRequestDTO));
    }

    @DeleteMapping("/ventas/{id}")
    public ResponseEntity<Void> eliminarVentaPorId(@PathVariable Long id) {
        ventaService.eliminarVentaPorId(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

}