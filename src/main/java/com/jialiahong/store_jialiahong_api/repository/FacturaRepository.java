package com.jialiahong.store_jialiahong_api.repository;

import com.jialiahong.store_jialiahong_api.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FacturaRepository extends JpaRepository<Factura, Long> {

    Optional<Factura> findByNumeroFactura(String numeroFactura);

    // Navega la relacion Factura -> Cliente -> identificacion
    List<Factura> findByCliente_Identificacion(String identificacion);

    boolean existsByNumeroFactura(String numeroFactura);
}