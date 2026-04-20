package com.example.cleanpedidos.usecase;

import com.example.cleanpedidos.domain.valueobject.Dinero;

public record LineaPedidoDto(String productoNombre, int cantidad, Dinero precioUnitario) {
}