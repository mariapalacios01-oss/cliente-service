package com.denkitronik.clienteservice.domain.services;

import com.denkitronik.clienteservice.domain.entities.Cliente;
import com.denkitronik.clienteservice.domain.entities.Region;
import com.denkitronik.clienteservice.domain.exception.ClienteNotFoundException;
import com.denkitronik.clienteservice.domain.exception.ClienteServiceException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface IClienteService {

    /**
     * Lista todos los clientes con paginación.
     */
    Page<Cliente> findAll(Pageable pageable);

    /**
     * Devuelve todos los clientes sin paginación.
     */
    List<Cliente> findAll();

    /**
     * Busca un cliente por ID.
     * @throws ClienteNotFoundException
     *         si no existe un cliente con ese ID
     */
    Cliente findById(Long id);

    /**
     * Crea o actualiza un cliente.
     * @throws ClienteServiceException
     *         si ocurre un error de base de datos
     */
    Cliente save(Cliente cliente);

    /**
     * Elimina un cliente por ID.
     * @throws ClienteNotFoundException
     *         si no existe un cliente con ese ID
     */
    void delete(Long id);

    /**
     * Devuelve todas las regiones disponibles.
     */
    List<Region> findAllRegiones();

    @Transactional
    Cliente update(Long id, Cliente nuevosDatos);
}
