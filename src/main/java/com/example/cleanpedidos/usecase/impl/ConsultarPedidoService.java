package com.example.cleanpedidos.usecase.impl;

import com.example.cleanpedidos.domain.entity.Pedido;
import com.example.cleanpedidos.domain.valueobject.PedidoId;
import com.example.cleanpedidos.usecase.ConsultarPedidoUseCase;
import com.example.cleanpedidos.usecase.PedidoResponse;
import com.example.cleanpedidos.usecase.port.PedidoRepositoryPort;

import java.util.List;
import java.util.stream.Collectors;

public class ConsultarPedidoService implements ConsultarPedidoUseCase {

    private final PedidoRepositoryPort pedidoRepository;

    public ConsultarPedidoService(PedidoRepositoryPort pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public PedidoResponse buscarPorId(PedidoId id) {
        Pedido pedido = pedidoRepository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        return mapToResponse(pedido);
    }

    @Override
    public List<PedidoResponse> listarTodos() {
        return pedidoRepository.buscarTodos().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private PedidoResponse mapToResponse(Pedido pedido) {
        return new PedidoResponse(
                pedido.getId(),
                pedido.getClienteNombre(),
                pedido.getLineas(),
                pedido.calcularTotal(),
                pedido.getEstado());
    }
}