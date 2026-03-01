package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
