package com.banco.clientes_service.cliente.mapper;
import com.banco.clientes_service.cliente.dto.ClienteDTO;
import com.banco.clientes_service.cliente.model.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {
    public ClienteDTO toDTO(Cliente cliente) {
        if (cliente == null) return null;
        return new ClienteDTO(
                cliente.getUsername(),
                cliente.getEmail(), cliente.getAddress()
        );
    }

    public Cliente toEntity(ClienteDTO dto) {
        if (dto == null) return null;
        Cliente cliente = new Cliente();
        cliente.setUsername(dto.getNombre());
        cliente.setEmail(dto.getEmail());
        cliente.setAddress(dto.getDireccion());
        return cliente;
    }
}