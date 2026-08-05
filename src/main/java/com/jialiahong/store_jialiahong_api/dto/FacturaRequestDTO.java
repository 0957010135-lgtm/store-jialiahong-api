package com.jialiahong.store_jialiahong_api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * DTO de entrada para generar una factura.
 * Solo se pide la identificacion del cliente (no el id interno) y el subtotal;
 * el IVA y el total los calcula el service para que no puedan ser manipulados
 * desde el cliente HTTP.
 */
public class FacturaRequestDTO {

    @NotBlank(message = "El numero de factura es obligatorio")
    private String numeroFactura;

    @NotBlank(message = "La identificacion del cliente es obligatoria")
    private String identificacionCliente;

    @NotNull(message = "El subtotal es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El subtotal debe ser mayor a 0")
    private BigDecimal subtotal;

    public FacturaRequestDTO() {
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public String getIdentificacionCliente() {
        return identificacionCliente;
    }

    public void setIdentificacionCliente(String identificacionCliente) {
        this.identificacionCliente = identificacionCliente;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}