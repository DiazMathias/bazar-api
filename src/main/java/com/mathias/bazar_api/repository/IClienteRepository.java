package com.mathias.bazar_api.repository;

import com.mathias.bazar_api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByDni(String dni);

    boolean existsByDniAndIdClienteNot(String dni, Long idCliente);

}
