package com;

import com.model.Cliente;
import com.service.ClienteService;
import com.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests de integración para {@link ClienteService}.
 * Usa el contexto completo de Spring Boot con H2 en memoria.
 */
@SpringBootTest
class ClienteServiceTest {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private ClienteRepository clienteRepository;

    /** Limpia la base de datos antes de cada test para evitar interferencias. */
    @BeforeEach
    void limpiar() {
        clienteRepository.deleteAll();
    }

    /**
     * Verifica que el contexto de Spring Boot arranca correctamente.
     */
    @Test
    void contextoCargaCorrectamente() {
        assertNotNull(clienteService);
    }

    /**
     * Verifica que se puede guardar un cliente y recuperarlo.
     */
    @Test
    void guardarYListarCliente() {
        Cliente c = new Cliente();
        c.setNombre("Ana García");
        c.setEmail("ana@email.com");
        c.setTelefono("600111222");

        clienteService.guardar(c);

        List<Cliente> lista = clienteService.listar();
        assertEquals(1, lista.size());
        assertEquals("Ana García", lista.get(0).getNombre());
    }

    /**
     * Verifica que se puede actualizar los datos de un cliente existente.
     */
    @Test
    void actualizarCliente() {
        Cliente c = new Cliente();
        c.setNombre("Luis");
        c.setEmail("luis@email.com");
        c.setTelefono("611000000");
        Cliente guardado = clienteService.guardar(c);

        Cliente nuevoDatos = new Cliente();
        nuevoDatos.setNombre("Luis Actualizado");
        nuevoDatos.setEmail("luis2@email.com");
        nuevoDatos.setTelefono("622000000");

        Cliente actualizado = clienteService.actualizar(guardado.getId(), nuevoDatos);
        assertEquals("Luis Actualizado", actualizado.getNombre());
        assertEquals("luis2@email.com", actualizado.getEmail());
    }

    /**
     * Verifica que se puede borrar un cliente y que la lista queda vacía.
     */
    @Test
    void borrarCliente() {
        Cliente c = new Cliente();
        c.setNombre("María");
        c.setEmail("maria@email.com");
        c.setTelefono("633000000");
        Cliente guardado = clienteService.guardar(c);

        clienteService.borrar(guardado.getId());

        List<Cliente> lista = clienteService.listar();
        assertTrue(lista.isEmpty());
    }

    /**
     * Verifica que actualizar un id inexistente lanza una excepción.
     */
    @Test
    void actualizarClienteInexistenteLanzaExcepcion() {
        Cliente nuevo = new Cliente();
        nuevo.setNombre("Fantasma");
        nuevo.setEmail("x@x.com");
        nuevo.setTelefono("000000000");

        assertThrows(RuntimeException.class, () ->
                clienteService.actualizar(999L, nuevo));
    }
}