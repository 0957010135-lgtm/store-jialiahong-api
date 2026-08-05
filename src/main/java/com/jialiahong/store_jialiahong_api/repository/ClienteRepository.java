package com.jialiahong.store_jialiahong_api.repository;

import com.jialiahong.store_jialiahong_api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA genera automaticamente la implementacion de este
 * repositorio (CRUD basico) a partir de la interfaz. Los metodos
 * findByIdentificacion y findByCiudad se generan solo con el nombre,
 * siguiendo la convencion de Spring Data.
 */
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByIdentificacion(String identificacion);

    List<Cliente> findByCiudadIgnoreCase(String ciudad);

    boolean existsByIdentificacion(String identificacion);
}