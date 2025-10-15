package com.banco.clientes_service.cliente.repository;

import com.banco.clientes_service.cliente.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository <Cliente, Long > {

}
