# Practic Spring Boot Java

A Spring Boot REST API for working with orders and products. The application uses PostgreSQL as a database and Spring Data JPA for data access.

## Stack

- Java 21
- Spring Boot 3.3.5
- Spring Web
- Spring Data JPA
- PostgreSQL
- Maven
- Docker Compose

## Implemented features

- `Order` class with fields: `id`, `totalCost`, `products`, `createdAt`;
- `Product` class with fields: `id`, `name`, `price`;
- `OrderRepository` for working with orders from the database;
- getting an order by `id`;
- getting all orders;
- adding a new order;
- deleting an order;
- updating an order;
- Spring Boot configuration through `application.yml`;
- PostgreSQL database configuration;
- `PingController` with the `GET /ping` endpoint;
- `OrderController` with the `/orders` endpoint.

## DB

The project uses PostgreSQL. The database can be started with Docker Compose.

```bash
docker compose up -d
```

Database settings from `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5434/spring_boot_db
    username: postgres
    password: postgres
```

Tables are created automatically by Hibernate because this option is enabled:

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: update
```

## Run

First, start PostgreSQL:

```bash
docker compose up -d
```

Then run the Spring Boot application:

```bash
mvn spring-boot:run
```

After starting the application, it will be available at:

```text
http://localhost:8080
```

## API testing

### 1. Check if the application is running

```bash
curl http://localhost:8080/ping
```

Expected response:

```text
OK
```

### 2. Get all orders

```bash
curl http://localhost:8080/orders
```

### 3. Get an order by id

```bash
curl http://localhost:8080/orders/1
```

### 4. Add a new order

```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{
    "products": [
      {
        "name": "Keyboard",
        "price": 1200.00
      },
      {
        "name": "Mouse",
        "price": 650.00
      }
    ]
  }'
```

The `id`, `createdAt`, and `totalCost` fields are generated automatically.

### 5. Update an order

```bash
curl -X PUT http://localhost:8080/orders/1 \
  -H "Content-Type: application/json" \
  -d '{
    "products": [
      {
        "name": "Monitor",
        "price": 7500.00
      },
      {
        "name": "HDMI Cable",
        "price": 300.00
      }
    ]
  }'
```

### 6. Delete an order

```bash
curl -X DELETE http://localhost:8080/orders/1
```

## Author 
Morphes
