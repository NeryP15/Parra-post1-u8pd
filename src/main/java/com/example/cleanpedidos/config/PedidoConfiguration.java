package com.example.cleanpedidos.config;

import com.example.cleanpedidos.adapter.out.persistence.PedidoJpaRepository;
import com.example.cleanpedidos.adapter.out.persistence.PedidoRepositoryAdapter;
import com.example.cleanpedidos.usecase.CrearPedidoUseCase;
import com.example.cleanpedidos.usecase.ConsultarPedidoUseCase;
import com.example.cleanpedidos.usecase.impl.CrearPedidoService;
import com.example.cleanpedidos.usecase.impl.ConsultarPedidoService;
import com.example.cleanpedidos.usecase.port.PedidoRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PedidoConfiguration {

    @Bean
    public PedidoRepositoryPort pedidoRepositoryPort(PedidoJpaRepository jpaRepository) {
        return new PedidoRepositoryAdapter(jpaRepository);
    }

    @Bean
    public CrearPedidoUseCase crearPedidoUseCase(PedidoRepositoryPort repository) {
        return new CrearPedidoService(repository);
    }

    @Bean
    public ConsultarPedidoUseCase consultarPedidoUseCase(PedidoRepositoryPort repository) {
        return new ConsultarPedidoService(repository);
    }
}