package com.example.ms_pedidos.Service;

import com.example.ms_pedidos.Dto.PedidoRequestDTO;
import com.example.ms_pedidos.Entity.Pedido;
import com.example.ms_pedidos.Exception.ResourceNotFoundException;
import com.example.ms_pedidos.Repository.PedidoRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository repository;

    public PedidoServiceImpl(PedidoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Pedido crearPedido(PedidoRequestDTO dto) {

        BigDecimal total = dto.getPrecioUnitario()
                .multiply(BigDecimal.valueOf(dto.getCantidad()));

        Pedido pedido = Pedido.builder()
                .cliente(dto.getCliente())
                .correoCliente(dto.getCorreoCliente())
                .productoId(dto.getProductoId())
                .nombreProducto(dto.getNombreProducto())
                .cantidad(dto.getCantidad())
                .precioUnitario(dto.getPrecioUnitario())
                .total(total)
                .estado("REGISTRADO")
                .fechaPedido(LocalDateTime.now())
                .build();

        return repository.save(pedido);
    }

    @Override
    public List<Pedido> listarPedidos() {
        return repository.findAll();
    }

    @Override
    public Pedido obtenerPedidoPorId(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
    }

    @Override
    public Pedido actualizarEstado(Long id, String estado) {

        Pedido pedido = obtenerPedidoPorId(id);

        pedido.setEstado(estado);

        return repository.save(pedido);
    }

    @Override
    public void eliminarPedido(Long id) {

        Pedido pedido = obtenerPedidoPorId(id);

        repository.delete(pedido);
    }
}