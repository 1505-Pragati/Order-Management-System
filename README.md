# Online Grocery Order Management API

A Spring Boot REST API for managing customers, grocery items, and orders. It uses Spring Data MongoDB and a local MongoDB Community Server.

## Requirements

- Java 17 or newer
- MongoDB Community Server 8.0, running on `localhost:27017`

## Run

```bash
sudo systemctl enable --now mongod
mongosh --quiet --eval 'db.runCommand({ping: 1})'
./gradlew bootRun
```

The API is available at `http://localhost:8080`. OpenAPI documentation is available at `http://localhost:8080/swagger-ui/index.html`.

The application connects to `mongodb://localhost:27017/online_grocery`. MongoDB stores data on disk, so records persist when the app stops.

## Endpoints

| Method | Path | Description |
| --- | --- | --- |
| GET, POST | `/api/customers` | List or create customers |
| GET, PUT, DELETE | `/api/customers/{id}` | Read, replace, or delete a customer |
| GET, POST | `/api/grocery-items` | List or create grocery items |
| GET, PUT, DELETE | `/api/grocery-items/{id}` | Read, replace, or delete a grocery item |
| GET, POST | `/api/orders` | List or create orders |
| GET, PUT, DELETE | `/api/orders/{id}` | Read, replace, or delete an order |

Orders refer to a customer and contain one or more grocery item lines. Deleting a customer or item referenced by an order returns `409 Conflict`; missing resources return `404 Not Found`; invalid request data returns `400 Bad Request`.

### Example requests

Create a customer:

```json
{
  "name": "Asha Patel",
  "email": "asha@example.com",
  "phone": "555-0100",
  "address": "12 Market Street"
}
```

Create a grocery item:

```json
{
  "name": "Apples",
  "description": "Fresh red apples",
  "price": 2.49,
  "stockQuantity": 30
}
```

Create an order with the IDs returned from the customer and item requests:

```json
{
  "customerId": "customer-id-from-response",
  "items": [
    {
      "groceryItemId": "item-id-from-response",
      "quantity": 3
    }
  ]
}
```

MongoDB-generated IDs are strings (ObjectIds). Orders embed item details and retain customer and grocery item IDs. Deleting a customer or item referenced by an existing order returns `409 Conflict`.

## Test

Make sure the local MongoDB service is running before executing the integration tests.

```bash
./gradlew test
```
