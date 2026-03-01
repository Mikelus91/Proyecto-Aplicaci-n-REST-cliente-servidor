package com.model;

import jakarta.persistence.*;
import java.util.List;

/**
 * Entidad que representa un cliente en la base de datos.
 * Está mapeada a la tabla "Clientes".
 */
@Entity
@Table(name = "Clientes")
public class Cliente {

    /** Identificador único del cliente, generado automáticamente. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre completo del cliente. */
    private String nombre;

    /** Dirección de correo electrónico del cliente. */
    private String email;

    /** Número de teléfono de contacto del cliente. */
    private String telefono;

    /** Lista de pedidos asociados a este cliente. */
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Pedido> pedidos;

    /** Constructor vacío requerido por JPA. */
    public Cliente() {}

    /** @return el id del cliente */
    public Long getId() { return id; }

    /** @param id el id a establecer */
    public void setId(Long id) { this.id = id; }

    /** @return el nombre del cliente */
    public String getNombre() { return nombre; }

    /** @param nombre el nombre a establecer */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** @return el email del cliente */
    public String getEmail() { return email; }

    /** @param email el email a establecer */
    public void setEmail(String email) { this.email = email; }

    /** @return el teléfono del cliente */
    public String getTelefono() { return telefono; }

    /** @param telefono el teléfono a establecer */
    public void setTelefono(String telefono) { this.telefono = telefono; }

    /** @return la lista de pedidos del cliente */
    public List<Pedido> getPedidos() { return pedidos; }

    /** @param pedidos la lista de pedidos a establecer */
    public void setPedidos(List<Pedido> pedidos) { this.pedidos = pedidos; }
}
