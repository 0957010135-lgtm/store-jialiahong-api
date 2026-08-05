package com.jialiahong.store_jialiahong_api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de salida para una factura. Incluye los datos del cliente
 * ya "aplanados" para que el consumidor de la API no tenga que hacer
 * otra consulta para saber a quien pertenece la factura.
 */
public class FacturaResponseDTO {

    private Long id;
    private String numeroFactura;
    private LocalDateTime fechaEmision;
    private String identificacionCliente;
    private String nombreCliente;
    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal total;

    public FacturaResponseDTO() {
    }

    public FacturaResponseDTO(Long id, String numeroFactura, LocalDateTime fechaEmision,
                              String identificacionCliente, String nombreCliente,
                              BigDecimal subtotal, BigDecimal iva, BigDecimal total) {
        this.id = id;
        this.numeroFactura = numeroFactura;
        this.fechaEmision = fechaEmision;
        this.identificacionCliente = identificacionCliente;
        this.nombreCliente = nombreCliente;
        this.subtotal = subtotal;
        this.iva = iva;
        this.total = total;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public LocalDateTime getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDateTime fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getIdentificacionCliente() {
        return identificacionCliente;
    }

    public void setIdentificacionCliente(String identificacionCliente) {
        this.identificacionCliente = identificacionCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getIva() {
        return iva;
    }

    public void setIva(BigDecimal iva) {
        this.iva = iva;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}