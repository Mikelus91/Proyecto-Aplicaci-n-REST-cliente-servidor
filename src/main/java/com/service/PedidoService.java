package com.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.repository.PedidoRepository;
import com.model.Pedido;

/**
 * Servicio que contiene la lógica de negocio para la entidad {@link Pedido}.
 * Actúa como capa intermedia entre el controlador y el repositorio.
 */
@Service
public class PedidoService {

    private final PedidoRepository repository;

    /**
     * Constructor con inyección de dependencias.
     * @param repository repositorio JPA de pedidos
     */
    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    /**
     * Devuelve todos los pedidos almacenados en la base de datos.
     * @return lista de pedidos
     */
    public List<Pedido> listar() {
        return repository.findAll();
    }

    /**
     * Guarda un nuevo pedido en la base de datos.
     * @param pedido objeto pedido a guardar
     * @return el pedido guardado con su id asignado
     */
    public Pedido guardar(Pedido pedido) {
        return repository.save(pedido);
    }

    /**
     * Actualiza los datos de un pedido existente.
     * @param id identificador del pedido a actualizar
     * @param nuevo objeto con los nuevos datos
     * @return el pedido actualizado
     * @throws RuntimeException si no se encuentra el pedido con ese id
     */
    public Pedido actualizar(Long id, Pedido nuevo) {
        Pedido existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));

        existente.setProducto(nuevo.getProducto());
        existente.setPrecio(nuevo.getPrecio());
        existente.setFecha(nuevo.getFecha());

        return repository.save(existente);
    }

    /**
     * Elimina un pedido de la base de datos por su id.
     * @param id identificador del pedido a eliminar
     */
    public void borrar(Long id) {
        repository.deleteById(id);
    }
}
