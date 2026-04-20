package com.example.cleanpedidos.adapter.out.persistence;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "lineas_pedido")
public class LineaPedidoJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productoNombre;
    private int cantidad;

    @Column(precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    // Constructor vacío
    protected LineaPedidoJpaEntity() {
    }

    public LineaPedidoJpaEntity(String productoNombre, int cantidad, BigDecimal precioUnitario) {
        this.productoNombre = productoNombre;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getProductoNombre() {
        return productoNombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }
}