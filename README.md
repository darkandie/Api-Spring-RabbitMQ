# btg-teste

API em **Spring Boot** que consome pedidos via **RabbitMQ**, persiste em **MongoDB** e expõe um endpoint REST para consulta paginada dos pedidos por cliente.

## Arquitetura

![Arquitetura e fluxo do btg-teste](docs/architecture.svg)

O fluxo completo, da mensagem publicada até a consulta pela API:

1. **Mensageria** — um produtor externo publica uma mensagem JSON na fila `ORDER_CREATED` do RabbitMQ, declarada em [RabbitMqConfig.java](src/main/java/carlos/oliveira/btg_teste/config/RabbitMqConfig.java).
2. **Consumo** — [OrderCreatedListener.java](src/main/java/carlos/oliveira/btg_teste/listener/OrderCreatedListener.java) escuta a fila e recebe o payload desserializado como [OrderCreatedEvent.java](src/main/java/carlos/oliveira/btg_teste/listener/dto/OrderCreatedEvent.java).
3. **Regra de negócio** — [OrderService.java](src/main/java/carlos/oliveira/btg_teste/service/OrderService.java) calcula o valor total do pedido (soma de preço × quantidade dos itens) e monta a entidade [Order.java](src/main/java/carlos/oliveira/btg_teste/entity/Order.java).
4. **Persistência** — o pedido é salvo na coleção `tb_order` do MongoDB via [OrderRepository.java](src/main/java/carlos/oliveira/btg_teste/repository/OrderRepository.java), com índice em `customerId` para consultas por cliente.
5. **Consulta** — [OrderController.java](src/main/java/carlos/oliveira/btg_teste/controller/OrderController.java) expõe `GET /customers/{customerId}/orders`, retornando os pedidos paginados em [OrderApiResponse.java](src/main/java/carlos/oliveira/btg_teste/controller/dto/OrderApiResponse.java), com dados em [OrderResponse.java](src/main/java/carlos/oliveira/btg_teste/controller/dto/OrderResponse.java) e metadados de paginação em [PaginationResponse.java](src/main/java/carlos/oliveira/btg_teste/controller/dto/PaginationResponse.java).

## Subindo as dependências (MongoDB e RabbitMQ)

```bash
cd local
docker-compose up -d
```

- MongoDB fica disponível em `localhost:27017` (usuário/senha `admin`/`admin`, banco `btgpactualdb`).
- RabbitMQ fica disponível em `localhost:5672`, com painel de gerência em `http://localhost:15672`.

## Rodando localmente

```bash
./mvnw spring-boot:run
```

## Endpoints

### Listar pedidos de um cliente

```
GET /customers/{customerId}/orders?page=0&pageSize=10
```

## Mensageria

Fila consumida: `ORDER_CREATED`

Formato esperado da mensagem:

```json
{
  "codigoPedido": 1,
  "codigoCliente": 100,
  "itens": [
    { "produto": "produto-x", "quantidade": 2, "preco": 10.50 }
  ]
}
```
