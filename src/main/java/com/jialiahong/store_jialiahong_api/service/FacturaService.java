package com.jialiahong.store_jialiahong_api.service;

import com.jialiahong.store_jialiahong_api.dto.FacturaRequestDTO;
import com.jialiahong.store_jialiahong_api.dto.FacturaResponseDTO;
import com.jialiahong.store_jialiahong_api.exception.DuplicateResourceException;
import com.jialiahong.store_jialiahong_api.exception.ResourceNotFoundException;
import com.jialiahong.store_jialiahong_api.model.Cliente;
import com.jialiahong.store_jialiahong_api.model.Factura;
import com.jialiahong.store_jialiahong_api.repository.FacturaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FacturaService {

    // IVA vigente en Ecuador. Se calcula en el servidor para que no pueda
    // ser manipulado desde el cliente HTTP.
    private static final BigDecimal PORCENTAJE_IVA = new BigDecimal("0.15");

    private final FacturaRepository facturaRepository;
    private final ClienteService clienteService;

    public FacturaService(FacturaRepository facturaRepository, ClienteService clienteService) {
        this.facturaRepository = facturaRepository;
        this.clienteService = clienteService;
    }

    @Transactional
    public FacturaResponseDTO generar(FacturaRequestDTO request) {
        if (facturaRepository.existsByNumeroFactura(request.getNumeroFactura())) {
            throw new DuplicateResourceException(
                    "Ya existe una factura con el numero " + request.getNumeroFactura());
        }

        // Comunicacion entre servicios: valida que el cliente exista
        // antes de generar la factura (requisito explicito de la actividad).
        Cliente cliente = clienteService.obtenerClienteOrThrow(request.getIdentificacionCliente());

        BigDecimal subtotal = request.getSubtotal().setScale(2, RoundingMode.HALF_UP);
        BigDecimal iva = subtotal.multiply(PORCENTAJE_IVA).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.add(iva);

        Factura factura = new Factura(
                request.getNumeroFactura(),
                LocalDateTime.now(),
                cliente,
                subtotal,
                iva,
                total
        );

        Factura guardada = facturaRepository.save(factura);
        return toResponseDTO(guardada);
    }

    @Transactional(readOnly = true)
    public List<FacturaResponseDTO> listarTodas() {
        return facturaRepository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public FacturaResponseDTO buscarPorNumero(String numeroFactura) {
        Factura factura = facturaRepository.findByNumeroFactura(numeroFactura)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existe una factura con el numero " + numeroFactura));
        return toResponseDTO(factura);
    }

    @Transactional(readOnly = true)
    public List<FacturaResponseDTO> buscarPorCliente(String identificacionCliente) {
        // Tambien validamos que el cliente exista, para dar un 404 claro
        // en vez de simplemente devolver una lista vacia.
        clienteService.obtenerClienteOrThrow(identificacionCliente);

        return facturaRepository.findByCliente_Identificacion(identificacionCliente).stream()
                .map(this::toResponseDTO)
                .toList();
    }

    private FacturaResponseDTO toResponseDTO(Factura factura) {
        Cliente cliente = factura.getCliente();
        return new FacturaResponseDTO(
                factura.getId(),
                factura.getNumeroFactura(),
                factura.getFechaEmision(),
                cliente.getIdentificacion(),
                cliente.getNombres() + " " + cliente.getApellidos(),
                factura.getSubtotal(),
                factura.getIva(),
                factura.getTotal()
        );
    }
}