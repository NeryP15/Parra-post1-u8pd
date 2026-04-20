package com.example.cleanpedidos.domain.valueobject;

import java.util.UUID;

public record PedidoId(UUID value) {

    public static PedidoId nuevo() {
        return new PedidoId(UUID.randomUUID());
    }

    public PedidoId {
        if (value == null) {
            throw new IllegalArgumentException("PedidoId no puede ser null");
        }
    }
}