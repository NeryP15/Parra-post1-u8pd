package com.example.cleanpedidos.adapter.out.persistence;

import com.example.cleanpedidos.domain.entity.Pedido;
import com.example.cleanpedidos.domain.valueobject.Dinero;
import com.example.cleanpedidos.domain.valueobject.LineaPedido;
import com.example.cleanpedidos.domain.valueobject.PedidoId;
import com.example.cleanpedidos.usecase.port.PedidoRepositoryPort;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PedidoRepositoryAdapter implements PedidoRepositoryPort {

    private final PedidoJpaRepository jpaRepository;

    public PedidoRepositoryAdapter(PedidoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void guardar(Pedido pedido) {
        PedidoJpaEntity entity = mapToEntity(pedido);
        jpaRepository.save(entity);
    }

    @Override
    public Optional<Pedido> buscarPorId(PedidoId id) {
        return jpaRepository.findById(id.value()).map(this::mapToDomain);
    }

    @Override
    public List<Pedido> buscarTodos() {
        return jpaRepository.findAll().stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    private PedidoJpaEntity mapToEntity(Pedido pedido) {
        List<LineaPedidoJpaEntity> lineas = pedido.getLineas().stream()
                .map(linea -> new LineaPedidoJpaEntity(
                        linea.productoNombre(),
                        linea.cantidad(),
                        linea.precioUnitario().value()))
                .collect(Collectors.toList());

        return new PedidoJpaEntity(
                pedido.getId().value(),
                pedido.getClienteNombre(),
                pedido.getEstado(),
                lineas);
    }

    private Pedido mapToDomain(PedidoJpaEntity entity) {
        Pedido pedido = new Pedido(new PedidoId(entity.getId()), entity.getClienteNombre());

        for (LineaPedidoJpaEntity lineaEntity : entity.getLineas()) {
            LineaPedido linea = new LineaPedido(
                    lineaEntity.getProductoNombre(),
                    lineaEntity.getCantidad(),
                    new Dinero(lineaEntity.getPrecioUnitario()));
            pedido.agregarLinea(linea);
        }

        // Set estado
        if (entity.getEstado() == com.example.cleanpedidos.domain.valueobject.EstadoPedido.CONFIRMADO) {
            pedido.confirmar();
        }

        return pedido;
    }
}