package com.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.service.PedidoService;
import com.model.Pedido;

/**
 * Controlador REST para la entidad {@link Pedido}.
 * Expone los endpoints CRUD bajo la ruta /api/pedidos.
 */
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    /**
     * Constructor con inyección de dependencias.
     * @param service servicio de pedidos
     */
    public PedidoController(PedidoService service) {
        this.service = service;
    }

    /**
     * Lista todos los pedidos.
     * GET /api/pedidos
     * @return lista de pedidos
     */
    @GetMapping
    public List<Pedido> listar() {
        return service.listar();
    }

    /**
     * Crea un nuevo pedido.
     * POST /api/pedidos
     * @param pedido datos del pedido a crear
     * @return el pedido creado
     */
    @PostMapping
    public Pedido crear(@RequestBody Pedido pedido) {
        return service.guardar(pedido);
    }

    /**
     * Actualiza un pedido existente.
     * PUT /api/pedidos/{id}
     * @param id identificador del pedido
     * @param pedido nuevos datos del pedido
     * @return el pedido actualizado
     */
    @PutMapping("/{id}")
    public Pedido actualizar(@PathVariable Long id,
                             @RequestBody Pedido pedido) {
        return service.actualizar(id, pedido);
    }

    /**
     * Elimina un pedido por su id.
     * DELETE /api/pedidos/{id}
     * @param id identificador del pedido a eliminar
     */
    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id) {
        service.borrar(id);
    }
}
