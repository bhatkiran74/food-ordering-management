# Food Ordering Management

A Java/Spring Boot backend for placing and tracking food orders. The order service persists order data in PostgreSQL and coordinates payment and restaurant approval through Kafka messages.

## Project structure

| Module | Responsibility |
|---|---|
| `order-service` | Order API, domain logic, PostgreSQL persistence, and Kafka messaging |
| `customer-service` | Customer-service module scaffold; no customer HTTP endpoints are currently implemented |
| `common` | Shared application and domain code |
| `infrastructure` | Kafka producer, consumer, configuration, and message models |

The project is a Maven multi-module build. The root POM configures Spring Boot 3.5.4 and Java 21 source/target levels; its compiler plugin also sets Java release 17.

## Requirements

- JDK 21
- Maven
- Docker with the Compose plugin, for the Kafka infrastructure
- PostgreSQL reachable at `localhost:5432`

The application configuration uses the PostgreSQL database `postgres`, username `postgres`, and password `root`. These are development defaults in `application.yml`; change them for your environment. PostgreSQL is not included in the repository's Compose configuration.

## Start the dependencies

Start Zookeeper, the three-node Kafka cluster, Schema Registry, and Kafka Manager from the Compose directory:

```powershell
cd infrastructure\docker-compose
docker-compose -f common.yml -f zookeeper.yml up
docker-compose -f common.yml -f kafka_cluster.yml up

docker exec docker-compose-zookeeper-1 bash -c "echo ruok | nc localhost 2181"

docker rm -f docker-compose-init-kafka-1
docker-compose -f common.yml -f init_kafka.yml up

```

The stack exposes Kafka on ports `19092`, `29092`, and `39092`, Schema Registry on `8081`, and Kafka Manager on `9000`. The order service expects all three Kafka broker ports and Schema Registry to be available.

To create the application topics for a fresh environment, run this after Kafka is ready:

```powershell
docker compose -f common.yml -f zookeeper.yml -f kafka_cluster.yml -f init_kafka.yml run --rm init-kafka
```

**Warning:** `init_kafka.yml` deletes and recreates the payment and restaurant-approval topics. Do not run it if you need to preserve their existing messages.

## Build and run the order service

From the repository root, build the order container and its Maven dependencies:

```powershell
mvn -pl order-service\order-container -am package
```

Then start it:

```powershell
java -jar .\order-service\order-container\target\order-container-1.0-SNAPSHOT.jar
```

The API listens on `http://localhost:8181`. The order service runs SQL initialization on startup; `init-schema.sql` drops and recreates the `order` schema. **Use a disposable development database unless you have changed this initialization behavior.**

## Order API

Both endpoints use the `/orders` base path. The controller produces the vendor media type `application/vnd.api.v1+json`.

| Method | Path | Description | Success |
|---|---|---|---|
| `POST` | `/orders/createOrder` | Submit an order with customer, restaurant, price, items, and address data | `201 Created`; returns a tracking ID and status |
| `GET` | `/orders/{trackingId}` | Retrieve status and failure messages for an order | `200 OK` |

Example tracking request:

```http
GET /orders/00000000-0000-0000-0000-000000000000
Accept: application/vnd.api.v1+json
```

Order creation publishes payment and restaurant-approval requests. The corresponding responses are consumed from Kafka; payment processing and restaurant operations are external to this repository.

## Development notes

- Service configuration is under `order-service\order-container\src\main\resources\application.yml`.
- Kafka and Schema Registry Compose definitions are under `infrastructure\docker-compose`.
- The customer service is configured for port `8184`, but currently has no customer REST endpoints.
- No automated test sources are currently included.
