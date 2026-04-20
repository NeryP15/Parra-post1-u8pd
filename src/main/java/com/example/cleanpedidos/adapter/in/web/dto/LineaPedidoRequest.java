package com.example.cleanpedidos.adapter.in.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record LineaPedidoRequest(
        @NotBlank(message = "Producto nombre es obligatorio") String productoNombre,

        @Positive(message = "Cantidad debe ser mayor que 0") int cantidad,

        BigDecimal precioUnitario) {
}