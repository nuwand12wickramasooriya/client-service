# Client Management API

A Java 21 / Spring Boot 3 REST service for client creation, update, inquiry, pagination, and retrieval of JSONPlaceholder users. Persistence uses Spring Data JPA and Microsoft SQL Server.

## Requirements

- JDK 21
- Maven 3.9+
- Microsoft SQL Server with the `MSSQLSERVER02` instance running locally

## Database setup

Run [`database/create-database.sql`](database/create-database.sql) against your SQL Server instance. It creates `TESTDB` and the `dbo.client` table if they do not already exist. The application uses Hibernate `ddl-auto: update` to keep the schema aligned during local development; use managed migrations rather than `update` in production.

The default connection uses Windows Authentication for `localhost\MSSQLSERVER02`, connects to `TESTDB`, and trusts the server certificate for local encrypted connections. The JDBC driver must be able to load its Windows authentication DLL; make sure the matching `mssql-jdbc_auth` DLL for your driver version and Java architecture is on `java.library.path`.

To override the connection URL:

```powershell
$env:DB_URL = "jdbc:sqlserver://localhost;instanceName=MSSQLSERVER02;databaseName=TESTDB;encrypt=true;trustServerCertificate=true;integratedSecurity=true"
```

Run [`database/create-database.sql`](database/create-database.sql) using a SQL Server account with permission to create the database and table.

## Package structure

Java packages under `com.interview.client` are organized by responsibility:

- `api`: controllers, HTTP request/response models, and API configuration.
- `application`: use cases and shared DTOs that map between the API and domain.
- `domain`: business entities, repository contracts, and services.
- `infrastructure`: JPA repositories, external REST integrations, configuration, logging, and mappers.

## Run

From the project root:

```powershell
mvn spring-boot:run
```

The API listens on `http://localhost:8080`. OpenAPI documentation is available at:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Endpoints

| Method | Path | Description |
|---|---|---|
| POST | `/api/clients` | Create a client; responds `201 Created` |
| PUT | `/api/clients/{id}` | Replace client fields and return the updated record |
| GET | `/api/clients/{id}` | Get a client by id |
| GET | `/api/clients?page=0` | Get a page of 10 clients |
| GET | `/api/external/users` | Retrieve users from JSONPlaceholder |

Validation errors return HTTP 400, missing clients return HTTP 404, duplicate unique values return HTTP 409, and external API failures return HTTP 502. Other unexpected errors return HTTP 500.

Client creation and update request bodies:

```json
{
  "name": "John Doe",
  "email": "john@email.com",
  "phone": "0123456789"
}
```

Import [`postman/Client-Management-API.postman_collection.json`](postman/Client-Management-API.postman_collection.json) into Postman. Set `clientId` to an existing client id when trying update and inquiry requests.

## Logging and configuration

Application logs, including API method, URL, status and JSON bodies, are written to `logs/application.log`. Email, phone, password, and token values are redacted; non-JSON bodies are omitted and logged bodies are capped. The database URL, allowed CORS origins, and external users endpoint can be overridden with `DB_URL`, `CORS_ALLOWED_ORIGINS`, and `EXTERNAL_USERS_URL`, respectively.

The external service client uses a 3-second connection timeout and a 5-second read timeout.
