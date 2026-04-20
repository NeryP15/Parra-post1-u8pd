package com.example.cleanpedidos.domain.valueobject;

import java.math.BigDecimal;

public record Dinero(BigDecimal value) {

    public Dinero {
        if (value == null) {
            throw new IllegalArgumentException("Dinero no puede ser null");
        }
        if (value.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Dinero no puede ser negativo");
        }
    }

    public Dinero sumar(Dinero otro) {
        return new Dinero(this.value.add(otro.value));
    }
}