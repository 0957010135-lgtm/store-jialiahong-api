package com.jialiahong.store_jialiahong_api.controller;

import com.jialiahong.store_jialiahong_api.dto.ClienteRequestDTO;
import com.jialiahong.store_jialiahong_api.dto.ClienteResponseDTO;
import com.jialiahong.store_jialiahong_api.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints REST para la gestion de clientes de todas las sucursales.
 * Base: /api/v1/clientes
 */
@RestController
@RequestMapping("/api/v1/clientes")
@Tag(name = "Clientes", description = "Gestion de clientes de Store Jia Lia Hong")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @Operation(summary = "Registrar un nuevo cliente")
    @PostMapping
    public ResponseEntity<ClienteResponseDTO> registrar(@Valid @RequestBody ClienteRequestDTO request) {
        ClienteResponseDTO creado = clienteService.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @Operation(summary = "Consultar todos los clientes")
    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listarTodos() {
        return ResponseEntity.ok(clienteService.listarTodos());
    }

    @Operation(summary = "Consultar un cliente por su identificacion (cedula/RUC)")
    @GetMapping("/{identificacion}")
    public ResponseEntity<ClienteResponseDTO> buscarPorIdentificacion(@PathVariable String identificacion) {
        return ResponseEntity.ok(clienteService.buscarPorIdentificacion(identificacion));
    }

    @Operation(summary = "Consultar clientes por ciudad")
    @GetMapping("/ciudad/{ciudad}")
    public ResponseEntity<List<ClienteResponseDTO>> buscarPorCiudad(@PathVariable String ciudad) {
        return ResponseEntity.ok(clienteService.buscarPorCiudad(ciudad));
    }

    @Operation(summary = "Actualizar la informacion de un cliente")
    @PutMapping("/{identificacion}")
    public ResponseEntity<ClienteResponseDTO> actualizar(@PathVariable String identificacion,
                                                         @Valid @RequestBody ClienteRequestDTO request) {
        return ResponseEntity.ok(clienteService.actualizar(identificacion, request));
    }

    @Operation(summary = "Eliminar un cliente")
    @DeleteMapping("/{identificacion}")
    public ResponseEntity<Void> eliminar(@PathVariable String identificacion) {
        clienteService.eliminar(identificacion);
        return ResponseEntity.noContent().build();
    }
}