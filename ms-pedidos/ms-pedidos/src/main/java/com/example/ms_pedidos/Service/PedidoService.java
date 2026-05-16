package com.example.ms_pedidos.Service;

import com.example.ms_pedidos.Dto.PedidoRequestDTO;
import com.example.ms_pedidos.Entity.Pedido;

import java.util.List;

public interface PedidoService {

    Pedido crearPedido(PedidoRequestDTO dto);

    List<Pedido> listarPedidos();

    Pedido obtenerPedidoPorId(Long id);

    Pedido actualizarEstado(Long id, String estado);

    void eliminarPedido(Long id);
}