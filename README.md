# Order Service

A Spring Boot microservice that:
- **EXPOSES_API**: REST API endpoints at `/api/orders`
- **EMITS_EVENT**: Publishes Kafka events to `order.created` topic

## Endpoints

- `GET /api/orders/{orderId}` - Get order by ID
- `POST /api/orders` - Create a new order (emits Kafka event)

## Kafka Events

- Topic: `order.created`
- Emitted when an order is created

## Running

```bash
mvn spring-boot:run
```

Service runs on port 8080.
