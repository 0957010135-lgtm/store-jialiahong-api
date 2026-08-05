package com.jialiahong.store_jialiahong_api.controller;

import com.jialiahong.store_jialiahong_api.dto.FacturaRequestDTO;
import com.jialiahong.store_jialiahong_api.dto.FacturaResponseDTO;
import com.jialiahong.store_jialiahong_api.service.FacturaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints REST para la emision y consulta de facturas electronicas.
 * Base: /api/v1/facturas
 */
@RestController
@RequestMapping("/api/v1/facturas")
@Tag(name = "Facturacion", description = "Emision y consulta de facturas electronicas")
public class FacturaController {

    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @Operation(summary = "Generar una factura (valida que el cliente exista)")
    @PostMapping
    public ResponseEntity<FacturaResponseDTO> generar(@Valid @RequestBody FacturaRequestDTO request) {
        FacturaResponseDTO creada = facturaService.generar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @Operation(summary = "Consultar todas las facturas")
    @GetMapping
    public ResponseEntity<List<FacturaResponseDTO>> listarTodas() {
        return ResponseEntity.ok(facturaService.listarTodas());
    }

    @Operation(summary = "Consultar una factura por su numero")
    @GetMapping("/{numeroFactura}")
    public ResponseEntity<FacturaResponseDTO> buscarPorNumero(@PathVariable String numeroFactura) {
        return ResponseEntity.ok(facturaService.buscarPorNumero(numeroFactura));
    }

    @Operation(summary = "Consultar las facturas emitidas a un cliente por su identificacion")
    @GetMapping("/cliente/{identificacion}")
    public ResponseEntity<List<FacturaResponseDTO>> buscarPorCliente(@PathVariable String identificacion) {
        return ResponseEntity.ok(facturaService.buscarPorCliente(identificacion));
    }
}