package com.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.service.ClienteService;
import com.model.Cliente;

/**
 * Controlador REST para la entidad {@link Cliente}.
 * Expone los endpoints CRUD bajo la ruta /api/clientes.
 */
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService service;

    /**
     * Constructor con inyección de dependencias.
     * @param service servicio de clientes
     */
    public ClienteController(ClienteService service) {
        this.service = service;
    }

    /**
     * Lista todos los clientes.
     * GET /api/clientes
     * @return lista de clientes
     */
    @GetMapping
    public List<Cliente> listar() {
        return service.listar();
    }

    /**
     * Crea un nuevo cliente.
     * POST /api/clientes
     * @param cliente datos del cliente a crear
     * @return el cliente creado
     */
    @PostMapping
    public Cliente crear(@RequestBody Cliente cliente) {
        return service.guardar(cliente);
    }

    /**
     * Actualiza un cliente existente.
     * PUT /api/clientes/{id}
     * @param id identificador del cliente
     * @param cliente nuevos datos del cliente
     * @return el cliente actualizado
     */
    @PutMapping("/{id}")
    public Cliente actualizar(@PathVariable Long id,
                              @RequestBody Cliente cliente) {
        return service.actualizar(id, cliente);
    }

    /**
     * Elimina un cliente por su id.
     * DELETE /api/clientes/{id}
     * @param id identificador del cliente a eliminar
     */
    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id) {
        service.borrar(id);
    }
}
