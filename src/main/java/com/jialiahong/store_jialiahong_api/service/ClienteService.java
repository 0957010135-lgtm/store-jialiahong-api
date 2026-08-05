package com.jialiahong.store_jialiahong_api.service;

import com.jialiahong.store_jialiahong_api.dto.ClienteRequestDTO;
import com.jialiahong.store_jialiahong_api.dto.ClienteResponseDTO;
import com.jialiahong.store_jialiahong_api.exception.DuplicateResourceException;
import com.jialiahong.store_jialiahong_api.exception.ResourceNotFoundException;
import com.jialiahong.store_jialiahong_api.model.Cliente;
import com.jialiahong.store_jialiahong_api.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public ClienteResponseDTO registrar(ClienteRequestDTO request) {
        if (clienteRepository.existsByIdentificacion(request.getIdentificacion())) {
            throw new DuplicateResourceException(
                    "Ya existe un cliente registrado con la identificacion " + request.getIdentificacion());
        }

        Cliente cliente = new Cliente(
                request.getIdentificacion(),
                request.getNombres(),
                request.getApellidos(),
                request.getCorreo(),
                request.getTelefono(),
                request.getDireccion(),
                request.getCiudad()
        );

        Cliente guardado = clienteRepository.save(cliente);
        return toResponseDTO(guardado);
    }

    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> listarTodos() {
        return clienteRepository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ClienteResponseDTO buscarPorIdentificacion(String identificacion) {
        Cliente cliente = obtenerClienteOrThrow(identificacion);
        return toResponseDTO(cliente);
    }

    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> buscarPorCiudad(String ciudad) {
        return clienteRepository.findByCiudadIgnoreCase(ciudad).stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Transactional
    public ClienteResponseDTO actualizar(String identificacion, ClienteRequestDTO request) {
        Cliente cliente = obtenerClienteOrThrow(identificacion);

        cliente.setNombres(request.getNombres());
        cliente.setApellidos(request.getApellidos());
        cliente.setCorreo(request.getCorreo());
        cliente.setTelefono(request.getTelefono());
        cliente.setDireccion(request.getDireccion());
        cliente.setCiudad(request.getCiudad());
        // La identificacion no se actualiza: es el identificador de negocio.

        Cliente actualizado = clienteRepository.save(cliente);
        return toResponseDTO(actualizado);
    }

    @Transactional
    public void eliminar(String identificacion) {
        Cliente cliente = obtenerClienteOrThrow(identificacion);
        clienteRepository.delete(cliente);
    }

    /**
     * Metodo interno reutilizado por otros servicios (p. ej. FacturaService)
     * para validar la existencia del cliente antes de generar una factura.
     */
    @Transactional(readOnly = true)
    public Cliente obtenerClienteOrThrow(String identificacion) {
        return clienteRepository.findByIdentificacion(identificacion)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existe un cliente con la identificacion " + identificacion));
    }

    private ClienteResponseDTO toResponseDTO(Cliente cliente) {
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getIdentificacion(),
                cliente.getNombres(),
                cliente.getApellidos(),
                cliente.getCorreo(),
                cliente.getTelefono(),
                cliente.getDireccion(),
                cliente.getCiudad()
        );
    }
}