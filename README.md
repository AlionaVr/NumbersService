# Stored Number Service

A simple Spring Boot REST API for storing and retrieving numbers using PostgreSQL.  
Includes Docker support for easy deployment and testing.

---

## Features
- Store numeric values in a PostgreSQL database
- Retrieve stored numbers
- Integration and unit tests included
- Lightweight Docker setup

---

## Tech Stack
- **Java 17+**
- **Spring Boot 3**
- **PostgreSQL**
- **Docker & Docker Compose**
- **JUnit / Mockito**

---

## Running with Docker

### Build the application
```bash
./mvnw clean package -DskipTests
```

### Start containers
```bash
docker compose up --build
```

By default, the service runs on **http://localhost:8080** and connects to PostgreSQL on **port 5432**.

---

## API Endpoints

There is  ```numbers-api.http``` file prepared for testing or the commands below can be used.

### Store a number
```bash
curl -X POST http://localhost:8080/api/numbers   -H "Content-Type: application/json"   -d '{"value": 42}'
```

**Response:**
```json
{
  "id": 1,
  "value": 42
}
```

---

### Get all stored numbers
```bash
curl -X GET http://localhost:8080/api/numbers
```

**Response:**
```json
[
  {"id": 1, "value": 42},
  {"id": 2, "value": 77}
]
```

---

## Running Tests

```bash
./mvnw test
```