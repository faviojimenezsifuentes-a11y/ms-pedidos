package com.example.ms_pedidos.Repository;

import com.example.ms_pedidos.Entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}