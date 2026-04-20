package com.example.cleanpedidos.domain.valueobject;

import java.math.BigDecimal;

public record LineaPedido(String productoNombre, int cantidad, Dinero precioUnitario) {

    public LineaPedido {
        if (productoNombre == null || productoNombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Producto nombre no puede ser null o vacío");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad debe ser mayor que 0");
        }
        if (precioUnitario == null) {
            throw new IllegalArgumentException("Precio unitario no puede ser null");
        }
    }

    public Dinero subtotal() {
        BigDecimal cantidadBD = BigDecimal.valueOf(cantidad);
        return new Dinero(precioUnitario.value().multiply(cantidadBD));
    }
}