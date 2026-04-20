package com.example.cleanpedidos.adapter.out.persistence;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "pedidos")
public class PedidoJpaEntity {

    @Id
    private UUID id;

    private String clienteNombre;

    @Enumerated(EnumType.STRING)
    private com.example.cleanpedidos.domain.valueobject.EstadoPedido estado;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id")
    private List<LineaPedidoJpaEntity> lineas;

    // Constructor vacío para JPA
    protected PedidoJpaEntity() {
    }

    public PedidoJpaEntity(UUID id, String clienteNombre,
            com.example.cleanpedidos.domain.valueobject.EstadoPedido estado, List<LineaPedidoJpaEntity> lineas) {
        this.id = id;
        this.clienteNombre = clienteNombre;
        this.estado = estado;
        this.lineas = lineas;
    }

    // Getters
    public UUID getId() {
        return id;
    }

    public String getClienteNombre() {
        return clienteNombre;
    }

    public com.example.cleanpedidos.domain.valueobject.EstadoPedido getEstado() {
        return estado;
    }

    public List<LineaPedidoJpaEntity> getLineas() {
        return lineas;
    }
}