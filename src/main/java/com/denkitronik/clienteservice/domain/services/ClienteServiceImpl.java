package com.denkitronik.clienteservice.domain.services;

import com.denkitronik.clienteservice.domain.entities.Region;
import com.denkitronik.clienteservice.domain.exception.ClienteNotFoundException;
import com.denkitronik.clienteservice.domain.exception.ClienteServiceException;
import com.denkitronik.clienteservice.domain.entities.Cliente;
import com.denkitronik.clienteservice.domain.repositories.IClienteDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ClienteServiceImpl implements IClienteService {

    @Autowired
    private IClienteDao clienteDao;

    @Override
    @Transactional(readOnly = true)
    public Page<Cliente> findAll(Pageable pageable) {
        return clienteDao.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cliente> findAll() {
        return clienteDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Cliente findById(Long id) {
        return clienteDao.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException(id));
    }

    @Override
    @Transactional
    public Cliente save(Cliente cliente) {
        try {
            return clienteDao.save(cliente);
        } catch (DataIntegrityViolationException ex) {
            throw new ClienteServiceException(
                    "Error al guardar el cliente: datos duplicados o restricción violada",
                    ex
            );
        }
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!clienteDao.existsById(id)) {
            throw new ClienteNotFoundException(id);
        }
        clienteDao.deleteById(id);
    }

    @Override
    public List<Region> findAllRegiones() {
        return List.of();
    }

    @Transactional
    @Override
    public Cliente update(Long id, Cliente nuevosDatos) {

        Cliente cliente = clienteDao.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException(id));

        cliente.setNombre(nuevosDatos.getNombre());
        cliente.setApellido(nuevosDatos.getApellido());
        cliente.setEmail(nuevosDatos.getEmail());
        cliente.setRegion(nuevosDatos.getRegion());

        try {
            return clienteDao.save(cliente);
        } catch (DataIntegrityViolationException ex) {
            throw new ClienteServiceException(
                    "Error al actualizar el cliente: datos duplicados o restricción violada",
                    ex
            );
        }
    }
}

