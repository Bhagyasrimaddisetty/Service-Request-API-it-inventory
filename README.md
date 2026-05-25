# IT Inventory & Service Request API

A RESTful backend service built with **Java**, **Spring Boot**, **Swagger/OpenAPI**, and **Docker** for managing IT asset inventory and service request ticketing — inspired by ITSM platforms like BMC Helix.

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.2.5 |
| API Docs | Swagger UI (SpringDoc OpenAPI) |
| Database | H2 (in-memory, dev/demo) |
| ORM | Spring Data JPA / Hibernate |
| Containerization | Docker, Docker Compose |
| Build Tool | Maven |
| Testing | JUnit 5, Mockito |

---

## Features

- **Asset Management** — Full CRUD for IT assets (laptops, servers, monitors, network devices)
- **Service Request Ticketing** — Raise, update, and resolve IT support tickets
- **Filtering** — Query assets by status, type, or assigned employee; tickets by priority or status
- **Swagger UI** — Interactive API documentation at `/swagger-ui.html`
- **Dockerized** — Single command to build & run the entire app
- **Input Validation** — `@Valid` annotations with proper HTTP error responses
- **Sample Data Seeder** — Auto-loads demo assets and service requests on startup

---

## Getting Started

### Option 1: Run with Docker (Recommended)

```bash
# Clone the repo
git clone https://github.com/YOUR_USERNAME/it-inventory-api.git
cd it-inventory-api

# Build and start
docker-compose up --build

# App runs at http://localhost:8080
```

### Option 2: Run Locally with Maven

```bash
# Prerequisites: Java 17+, Maven 3.8+
git clone https://github.com/YOUR_USERNAME/it-inventory-api.git
cd it-inventory-api

mvn clean install
mvn spring-boot:run
```

---

## API Endpoints

### Assets — `/api/assets`

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/assets` | Get all assets |
| GET | `/api/assets/{id}` | Get asset by ID |
| POST | `/api/assets` | Create new asset |
| PUT | `/api/assets/{id}` | Update asset |
| DELETE | `/api/assets/{id}` | Delete asset |
| GET | `/api/assets/status/{status}` | Filter by status |
| GET | `/api/assets/type/{type}` | Filter by type |
| GET | `/api/assets/assigned/{name}` | Assets by employee |

### Service Requests — `/api/service-requests`

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/service-requests` | Get all requests |
| GET | `/api/service-requests/{id}` | Get request by ID |
| POST | `/api/service-requests` | Create new request |
| PUT | `/api/service-requests/{id}` | Update request |
| DELETE | `/api/service-requests/{id}` | Delete request |
| GET | `/api/service-requests/status/{status}` | Filter by status |
| GET | `/api/service-requests/priority/{priority}` | Filter by priority |

**Total: 14 REST endpoints**

---

## Swagger UI

After starting the app, open:

```
http://localhost:8080/swagger-ui.html
```

You'll see all endpoints fully documented and interactively testable.

---

## Sample Request

**Create an asset:**
```http
POST /api/assets
Content-Type: application/json

{
  "name": "Dell Latitude 5540",
  "type": "LAPTOP",
  "serialNumber": "SN-DL-005",
  "status": "AVAILABLE",
  "location": "Pune Office - Floor 1"
}
```

**Raise a service request:**
```http
POST /api/service-requests
Content-Type: application/json

{
  "title": "Laptop not booting",
  "description": "Device shows black screen on startup.",
  "requesterName": "Bhagya Sri",
  "priority": "HIGH"
}
```

---

## Running Tests

```bash
mvn test
```

---

## Project Structure

```
src/
├── main/java/com/bhagya/inventory/
│   ├── controller/        # REST Controllers
│   ├── model/             # JPA Entities
│   ├── repository/        # Spring Data Repositories
│   ├── service/           # Business Logic
│   ├── DataSeeder.java    # Sample data loader
│   └── InventoryApplication.java
└── test/
    └── AssetServiceTest.java
```

---

## Author

**Maddisetty Bhagya Sri**  
B.Tech CSE (AI/ML) — Mohan Babu University  
[LinkedIn](#) | [GitHub](#)
