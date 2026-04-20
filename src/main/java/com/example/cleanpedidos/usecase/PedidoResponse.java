package com.example.cleanpedidos.usecase;

import com.example.cleanpedidos.domain.valueobject.Dinero;
import com.example.cleanpedidos.domain.valueobject.EstadoPedido;
import com.example.cleanpedidos.domain.valueobject.LineaPedido;
import com.example.cleanpedidos.domain.valueobject.PedidoId;

import java.util.List;

public record PedidoResponse(PedidoId id, String clienteNombre, List<LineaPedido> lineas, Dinero total,
        EstadoPedido estado) {
}