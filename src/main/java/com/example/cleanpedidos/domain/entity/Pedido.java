package com.example.cleanpedidos.domain.entity;

import com.example.cleanpedidos.domain.valueobject.Dinero;
import com.example.cleanpedidos.domain.valueobject.EstadoPedido;
import com.example.cleanpedidos.domain.valueobject.LineaPedido;
import com.example.cleanpedidos.domain.valueobject.PedidoId;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {

    private final PedidoId id;
    private final String clienteNombre;
    private final List<LineaPedido> lineas;
    private EstadoPedido estado;

    public Pedido(PedidoId id, String clienteNombre) {
        this.id = id;
        this.clienteNombre = clienteNombre;
        this.lineas = new ArrayList<>();
        this.estado = EstadoPedido.BORRADOR;
    }

    public PedidoId getId() {
        return id;
    }

    public String getClienteNombre() {
        return clienteNombre;
    }

    public List<LineaPedido> getLineas() {
        return Collections.unmodifiableList(lineas);
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void agregarLinea(LineaPedido linea) {
        if (estado != EstadoPedido.BORRADOR) {
            throw new IllegalStateException("Solo se pueden agregar líneas cuando el estado es BORRADOR");
        }
        lineas.add(linea);
    }

    public void confirmar() {
        if (lineas.isEmpty()) {
            throw new IllegalStateException("No se puede confirmar un pedido sin líneas");
        }
        this.estado = EstadoPedido.CONFIRMADO;
    }

    public Dinero calcularTotal() {
        return lineas.stream()
                .map(LineaPedido::subtotal)
                .reduce(new Dinero(BigDecimal.ZERO), Dinero::sumar);
    }
}