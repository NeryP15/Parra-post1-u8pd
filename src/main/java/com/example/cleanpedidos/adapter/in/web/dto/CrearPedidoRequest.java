package com.example.cleanpedidos.adapter.in.web.dto;

import com.example.cleanpedidos.domain.valueobject.Dinero;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record CrearPedidoRequest(
        @NotBlank(message = "Cliente nombre es obligatorio") String clienteNombre,

        @NotEmpty(message = "Debe tener al menos una línea") List<LineaPedidoRequest> lineas) {
}