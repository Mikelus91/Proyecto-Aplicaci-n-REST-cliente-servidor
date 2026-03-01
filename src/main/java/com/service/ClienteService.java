package com.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.repository.ClienteRepository;
import com.model.Cliente;

/**
 * Servicio que contiene la lógica de negocio para la entidad {@link Cliente}.
 * Actúa como capa intermedia entre el controlador y el repositorio.
 */
@Service
public class ClienteService {

    private final ClienteRepository repository;

    /**
     * Constructor con inyección de dependencias.
     * @param repository repositorio JPA de clientes
     */
    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    /**
     * Devuelve todos los clientes almacenados en la base de datos.
     * @return lista de clientes
     */
    public List<Cliente> listar() {
        return repository.findAll();
    }

    /**
     * Guarda un nuevo cliente en la base de datos.
     * @param cliente objeto cliente a guardar
     * @return el cliente guardado con su id asignado
     */
    public Cliente guardar(Cliente cliente) {
        return repository.save(cliente);
    }

    /**
     * Actualiza los datos de un cliente existente.
     * @param id identificador del cliente a actualizar
     * @param nuevo objeto con los nuevos datos
     * @return el cliente actualizado
     * @throws RuntimeException si no se encuentra el cliente con ese id
     */
    public Cliente actualizar(Long id, Cliente nuevo) {
        Cliente existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        existente.setNombre(nuevo.getNombre());
        existente.setEmail(nuevo.getEmail());
        existente.setTelefono(nuevo.getTelefono());

        return repository.save(existente);
    }

    /**
     * Elimina un cliente de la base de datos por su id.
     * @param id identificador del cliente a eliminar
     */
    public void borrar(Long id) {
        repository.deleteById(id);
    }
}
