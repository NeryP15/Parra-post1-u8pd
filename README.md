# Sistema de Gestión de Pedidos - Clean Architecture

Este proyecto implementa un sistema de gestión de pedidos aplicando Clean Architecture con Spring Boot 3 y Java 17.

## Arquitectura

El proyecto sigue los principios de Clean Architecture propuestos por Robert C. Martin, organizando el código en cuatro círculos concéntricos:

### Diagrama de los Círculos

```mermaid
graph TD
    A[Frameworks & Drivers] --> B[Interface Adapters]
    B --> C[Use Cases]
    C --> D[Entities]

    D --> E[Domain Rules]
    C --> F[Application Logic]
    B --> G[Controllers, Gateways]
    A --> H[Web, DB, External Interfaces]
```

- **Entities (Dominio)**: Contienen las reglas de negocio más importantes. Incluyen Value Objects y Aggregate Roots.
- **Use Cases**: Contienen la lógica de aplicación específica. Orquestan las entidades y definen los puertos de salida.
- **Interface Adapters**: Adaptan los datos entre el dominio y los frameworks externos. Incluyen Controllers y Repositories.
- **Frameworks & Drivers**: Contienen los detalles técnicos como bases de datos, frameworks web, etc.

Las dependencias siempre apuntan hacia adentro: el dominio no depende de frameworks.

## Tecnologías

- Java 17
- Spring Boot 3.2.0
- Spring Web
- Spring Data JPA
- H2 Database
- Validation

## Estructura del Proyecto

```
com.example.cleanpedidos
├── domain/
│   ├── entity/
│   │   └── Pedido.java
│   └── valueobject/
│       ├── PedidoId.java
│       ├── LineaPedido.java
│       ├── Dinero.java
│       └── EstadoPedido.java
├── usecase/
│   ├── CrearPedidoUseCase.java
│   ├── ConsultarPedidoUseCase.java
│   ├── PedidoResponse.java
│   ├── LineaPedidoDto.java
│   ├── port/
│   │   └── PedidoRepositoryPort.java
│   └── impl/
│       ├── CrearPedidoService.java
│       └── ConsultarPedidoService.java
├── adapter/
│   ├── in/web/
│   │   ├── PedidoController.java
│   │   └── dto/
│   │       ├── CrearPedidoRequest.java
│   │       ├── LineaPedidoRequest.java
│   │       └── PedidoResponse.java
│   └── out/persistence/
│       ├── PedidoJpaEntity.java
│       ├── LineaPedidoJpaEntity.java
│       ├── PedidoJpaRepository.java
│       └── PedidoRepositoryAdapter.java
├── config/
│   └── PedidoConfiguration.java
└── CleanPedidosApplication.java
```

## Ejecución

### Compilar

```bash
mvn clean compile
```

### Ejecutar

```bash
mvn spring-boot:run
```

La aplicación estará disponible en `http://localhost:8080`

## Endpoints de la API

### Crear Pedido
- **POST** `/api/pedidos`
- **Body**:
```json
{
  "clienteNombre": "Ana Garcia",
  "lineas": [
    {
      "productoNombre": "Laptop",
      "cantidad": 1,
      "precioUnitario": 1500.00
    }
  ]
}
```
- **Response**: `201 Created`
```json
{
  "pedidoId": "uuid"
}
```

### Consultar Pedido por ID
- **GET** `/api/pedidos/{id}`
- **Response**: `200 OK`
```json
{
  "id": "uuid",
  "clienteNombre": "Ana Garcia",
  "lineas": [...],
  "total": 1500.00,
  "estado": "CONFIRMADO"
}
```

### Listar Todos los Pedidos
- **GET** `/api/pedidos`
- **Response**: `200 OK`
```json
[
  {
    "id": "uuid",
    "clienteNombre": "Ana Garcia",
    "lineas": [...],
    "total": 1500.00,
    "estado": "CONFIRMADO"
  }
]
```

## Validaciones

- Cliente nombre no puede estar vacío
- Cantidad debe ser mayor que 0
- Precio unitario no puede ser negativo

## Base de Datos H2

La consola H2 está disponible en `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (vacío)

## Capturas de Pantalla

### Crear Pedido
![Crear Pedido](capturas/crear-pedido.png)

### Consultar Pedido
![Consultar Pedido](capturas/consultar-pedido.png)

### Listar Pedidos
![Listar Pedidos](capturas/listar-pedidos.png)