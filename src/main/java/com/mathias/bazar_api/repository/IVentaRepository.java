package com.mathias.bazar_api.repository;

import com.mathias.bazar_api.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IVentaRepository extends JpaRepository<Venta, Long> {
}