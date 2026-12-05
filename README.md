# First-Java-CRUD-REST

A Spring Boot CRUD application for managing customers. All operations are available through a JSON REST API and through a simple web page (`http://localhost:8080/`). The web page and the REST API use the same application data.

- **Author:** Salih Efe Öztürk
- **Student ID:** 79732
- **Teammate:** Sudenaz Çetinkaya (79730)
- **Application name:** First-Java-CRUD-REST
- **Version:** 1.0.0

## Technologies

- Java 17+ (tested with Java 21)
- Spring Boot 4.1 (Web MVC, Data JPA, Validation)
- H2 in-memory database (3 sample customers are loaded at startup)
- Maven (the Maven Wrapper is included, so Maven does not need to be installed)

## Running the application

Requirements: JDK 17 or newer.

```bash
git clone https://github.com/vistula-team-project-79732/First-Java-CRUD-REST.git
cd First-Java-CRUD-REST

# Windows
mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`.

- Web interface: http://localhost:8080/
- REST API: http://localhost:8080/api/customers

Run the automated tests:

```bash
mvnw.cmd test      # Windows
./mvnw test        # Linux / macOS
```

The data is stored in memory, so it is reset every time the application restarts.

## Data model

| Field       | Type   | Rules                     |
|-------------|--------|---------------------------|
| `id`        | number | generated automatically   |
| `firstName` | string | required                  |
| `lastName`  | string | required                  |
| `email`     | string | required, valid email     |

## API endpoints

| Method | Endpoint                      | Description                                    | Success          | Errors       |
|--------|-------------------------------|------------------------------------------------|------------------|--------------|
| GET    | `/api/customers`              | Return all customers                           | 200 OK           |              |
| GET    | `/api/customers?name=John`    | Filter customers by first or last name (case-insensitive, partial match) | 200 OK | |
| GET    | `/api/customers/{id}`         | Return a customer by ID                        | 200 OK           | 400, 404     |
| POST   | `/api/customers`              | Create a customer                              | 201 Created      | 400          |
| PUT    | `/api/customers/{id}`         | Update a customer                              | 200 OK           | 400, 404     |
| DELETE | `/api/customers/{id}`         | Delete a customer                              | 204 No Content   | 400, 404     |
| GET    | `/api/info`                   | Application information (no authentication)    | 200 OK           |              |
| GET    | `/api/customers/statistics`   | Customer statistics (added by partner via PR)  | 200 OK           |              |

Example statistics response:

```json
{"totalCustomers":3,"contributorStudentId":"79730"}
```

Errors are returned as JSON:

```json
{
  "timestamp": "2026-12-05T10:00:00Z",
  "status": 404,
  "error": "Not Found",
  "message": "Customer with id 999 not found",
  "path": "/api/customers/999",
  "details": []
}
```

## Example requests (curl)

On Windows PowerShell use `curl.exe` instead of `curl`.

```bash
# Application info
curl http://localhost:8080/api/info
# {"studentId":"79732","applicationName":"First-Java-CRUD-REST","version":"1.0.0"}

# All customers
curl http://localhost:8080/api/customers

# Customer by ID
curl http://localhost:8080/api/customers/1

# Filter by name
curl "http://localhost:8080/api/customers?name=John"

# Create
curl -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d "{\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"email\":\"jane.doe@example.com\"}"

# Update
curl -X PUT http://localhost:8080/api/customers/2 -H "Content-Type: application/json" -d "{\"firstName\":\"Anna\",\"lastName\":\"Nowak\",\"email\":\"anna.nowak@example.com\"}"

# Delete
curl -i -X DELETE http://localhost:8080/api/customers/3

# Not found (404)
curl -i http://localhost:8080/api/customers/999

# Statistics
curl http://localhost:8080/api/customers/statistics
```

All of these requests are also in [`api-requests.http`](api-requests.http) and can be run directly from IntelliJ IDEA.

## Screenshots

Screenshots of the tests are stored in the [`doc`](doc) directory:

| Screenshot | What it shows |
|------------|---------------|
| [01-app-running.png](doc/01-app-running.png) | Application running locally |
| [02-get-all.png](doc/02-get-all.png) | GET all customers |
| [03-get-by-id.png](doc/03-get-by-id.png) | GET customer by ID |
| [04-post.png](doc/04-post.png) | POST create customer (201) |
| [05-put.png](doc/05-put.png) | PUT update customer |
| [06-delete.png](doc/06-delete.png) | DELETE customer (204) |
| [07-filter.png](doc/07-filter.png) | Filtering customers by name |
| [08-error-404.png](doc/08-error-404.png) | Error response (404 Not Found) |
| [09-statistics.png](doc/09-statistics.png) | Statistics endpoint |

## Team collaboration (Pull Requests)

- Partner's contribution to this repository (statistics endpoint by Sudenaz Çetinkaya, 79730): https://github.com/vistula-team-project-79732/First-Java-CRUD-REST/pull/1
- My contribution to the partner's repository (statistics endpoint, 79732): https://github.com/naz79730/First-Java-CRUD-REST/pull/2
