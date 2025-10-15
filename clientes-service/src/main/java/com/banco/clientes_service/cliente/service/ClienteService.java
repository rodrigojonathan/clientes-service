package com.banco.clientes_service.cliente.service;

import com.banco.clientes_service.cliente.dto.ClienteDTO;
import com.banco.clientes_service.cliente.mapper.ClienteMapper;
import com.banco.clientes_service.cliente.model.Cliente;
import com.banco.clientes_service.cliente.repository.ClienteRepository;
import com.banco.clientes_service.exception.ClienteNotFoundException;
import jakarta.validation.Valid;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteService(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    @Cacheable(value ="clientes")
    public List<ClienteDTO> getAllClientes() {
        return clienteRepository.findAll()
                .stream()
                .map(clienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Cacheable(value = "clientes", key = "#id")
    public Optional<ClienteDTO> getClienteById(Long id) {
        return clienteRepository.findById(id).map(clienteMapper::toDTO);
    }

    @CacheEvict(value = "clientes", allEntries = true)
    public ClienteDTO saveCliente(ClienteDTO dto) {
        Cliente cliente = clienteMapper.toEntity(dto);
        Cliente saved = clienteRepository.save(cliente);
        return clienteMapper.toDTO(saved);
    }

    @CacheEvict(value = "clientes", allEntries = true)
    public List<ClienteDTO> saveClientes(List<ClienteDTO> clientesDTO) {
        List<Cliente> clientes = clientesDTO.stream()
                .map(clienteMapper::toEntity)
                .toList();
        List<Cliente> guardados = clienteRepository.saveAll(clientes);
        return guardados.stream()
                .map(clienteMapper::toDTO)
                .toList();
    }

    public void deleteCliente(Long id) {
        clienteRepository.deleteById(id);
    }

    public ClienteDTO updateCliente(Long id, @Valid ClienteDTO clienteDTO) {
        Cliente clienteEistente = clienteRepository.findById(id).orElseThrow(()-> new ClienteNotFoundException(id));
        clienteEistente.setUsername(clienteDTO.getNombre());
        clienteEistente.setEmail(clienteDTO.getEmail());
        clienteEistente.setAddress(clienteDTO.getDireccion());
        Cliente actualizado = clienteRepository.save(clienteEistente);
        return clienteMapper.toDTO(actualizado);
    }
}