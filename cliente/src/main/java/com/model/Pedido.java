package com.model;

import jakarta.persistence.*;

/**
 * Entidad que representa un pedido en la base de datos.
 * Está mapeada a la tabla "Pedidos" y tiene una relación
 * muchos-a-uno con {@link Cliente}.
 */
@Entity
@Table(name = "Pedidos")
public class Pedido {

    /** Identificador único del pedido, generado automáticamente. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre o descripción del producto pedido. */
    private String producto;

    /** Precio del pedido en euros. */
    private Double precio;

    /** Fecha del pedido en formato texto (ej: "2024-05-01"). */
    private String fecha;

    /** Cliente al que pertenece este pedido. */
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    /** Constructor vacío requerido por JPA. */
    public Pedido() {}

    /** @return el id del pedido */
    public Long getId() { return id; }

    /** @param id el id a establecer */
    public void setId(Long id) { this.id = id; }

    /** @return el producto del pedido */
    public String getProducto() { return producto; }

    /** @param producto el producto a establecer */
    public void setProducto(String producto) { this.producto = producto; }

    /** @return el precio del pedido */
    public Double getPrecio() { return precio; }

    /** @param precio el precio a establecer */
    public void setPrecio(Double precio) { this.precio = precio; }

    /** @return la fecha del pedido */
    public String getFecha() { return fecha; }

    /** @param fecha la fecha a establecer */
    public void setFecha(String fecha) { this.fecha = fecha; }

    /** @return el cliente asociado al pedido */
    public Cliente getCliente() { return cliente; }

    /** @param cliente el cliente a establecer */
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
}
