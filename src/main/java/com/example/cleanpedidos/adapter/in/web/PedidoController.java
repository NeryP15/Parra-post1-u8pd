package com.example.cleanpedidos.adapter.in.web;

import com.example.cleanpedidos.adapter.in.web.dto.CrearPedidoRequest;
import com.example.cleanpedidos.usecase.PedidoResponse;
import com.example.cleanpedidos.domain.valueobject.PedidoId;
import com.example.cleanpedidos.usecase.CrearPedidoUseCase;
import com.example.cleanpedidos.usecase.ConsultarPedidoUseCase;
import com.example.cleanpedidos.usecase.LineaPedidoDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final CrearPedidoUseCase crearPedidoUseCase;
    private final ConsultarPedidoUseCase consultarPedidoUseCase;

    public PedidoController(CrearPedidoUseCase crearPedidoUseCase, ConsultarPedidoUseCase consultarPedidoUseCase) {
        this.crearPedidoUseCase = crearPedidoUseCase;
        this.consultarPedidoUseCase = consultarPedidoUseCase;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> crearPedido(@Valid @RequestBody CrearPedidoRequest request) {
        List<LineaPedidoDto> lineas = request.lineas().stream()
                .map(dto -> new LineaPedidoDto(dto.productoNombre(), dto.cantidad(),
                        new com.example.cleanpedidos.domain.valueobject.Dinero(dto.precioUnitario())))
                .collect(Collectors.toList());

        PedidoId id = crearPedidoUseCase.ejecutar(request.clienteNombre(), lineas);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("pedidoId", id.value().toString()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> obtenerPedido(@PathVariable String id) {
        PedidoId pedidoId = new PedidoId(java.util.UUID.fromString(id));
        PedidoResponse response = consultarPedidoUseCase.buscarPorId(pedidoId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> listarPedidos() {
        List<PedidoResponse> responses = consultarPedidoUseCase.listarTodos();
        return ResponseEntity.ok(responses);
    }
}