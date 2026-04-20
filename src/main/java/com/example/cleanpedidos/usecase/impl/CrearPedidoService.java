package com.example.cleanpedidos.usecase.impl;

import com.example.cleanpedidos.domain.entity.Pedido;
import com.example.cleanpedidos.domain.valueobject.LineaPedido;
import com.example.cleanpedidos.domain.valueobject.PedidoId;
import com.example.cleanpedidos.usecase.CrearPedidoUseCase;
import com.example.cleanpedidos.usecase.LineaPedidoDto;
import com.example.cleanpedidos.usecase.port.PedidoRepositoryPort;

import java.util.List;

public class CrearPedidoService implements CrearPedidoUseCase {

    private final PedidoRepositoryPort pedidoRepository;

    public CrearPedidoService(PedidoRepositoryPort pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public PedidoId ejecutar(String clienteNombre, List<LineaPedidoDto> lineas) {
        PedidoId id = PedidoId.nuevo();
        Pedido pedido = new Pedido(id, clienteNombre);

        for (LineaPedidoDto dto : lineas) {
            LineaPedido linea = new LineaPedido(dto.productoNombre(), dto.cantidad(), dto.precioUnitario());
            pedido.agregarLinea(linea);
        }

        pedido.confirmar();
        pedidoRepository.guardar(pedido);

        return id;
    }
}