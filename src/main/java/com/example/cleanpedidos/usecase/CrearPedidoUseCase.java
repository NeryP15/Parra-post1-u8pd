package com.example.cleanpedidos.usecase;

import com.example.cleanpedidos.domain.valueobject.PedidoId;

public interface CrearPedidoUseCase {

    PedidoId ejecutar(String clienteNombre, java.util.List<LineaPedidoDto> lineas);
}