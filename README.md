# TaskManager API

RESTful Task Management API built with Java and Spring Boot.

A layered backend project for creating users and managing their tasks, with DTO-based request/response handling, bean validation, pagination, sorting, search, and status filtering.

## Tech Stack

- Java 21
- Spring Boot 4.2.0 (Spring Web MVC)
- Spring Data JPA / Hibernate
- Bean Validation (Jakarta Validation)
- H2 in-memory database (with H2 Console)
- Maven (Maven Wrapper included)

## Features

- Task CRUD: create, read, update, and delete tasks
- Partial update of a task's status (`PENDING`, `IN_PROGRESS`, `COMPLETED`)
- Paginated task listing with sorting (by field and direction)
- Filter tasks by status and search by keyword
- User endpoints: create a user, get a user by ID, and list a user's tasks
- One-to-many relationship between `User` and `Task` (JPA/Hibernate)
- Request/response DTOs for tasks, so entities are not exposed directly
- Bean validation on task create/update requests
- Global exception handling with structured error responses
- H2 Console enabled for inspecting the in-memory database locally

## API Endpoints

Base URL (local): `http://localhost:8080`

### Tasks

| Method | Path | Description |
| --- | --- | --- |
| GET | `/api/v1/hello` | Simple health/hello check |
| POST | `/api/v1/tasks` | Create a new task |
| GET | `/api/v1/tasks` | List tasks with pagination, sorting, status filter, and search |
| GET | `/api/v1/tasks/{id}` | Get a task by ID |
| PUT | `/api/v1/tasks/{id}` | Update a task |
| PATCH | `/api/v1/tasks/{id}/status?status=COMPLETED` | Update only a task's status |
| DELETE | `/api/v1/tasks/{id}` | Delete a task |

Query parameters for `GET /api/v1/tasks` (all optional): `page` (default `0`), `size` (default `10`), `sortBy` (default `id`), `direction` (`asc`/`desc`, default `asc`), `status`, and `search`.

### Users

| Method | Path | Description |
| --- | --- | --- |
| POST | `/api/v1/users` | Create a new user |
| GET | `/api/v1/users/{id}` | Get a user by ID |
| GET | `/api/v1/users/{id}/tasks` | List all tasks belonging to a user |

## Example: Create a Task

Request:

```http
POST /api/v1/tasks
Content-Type: application/json
```

```json
{
  "title": "Learn Spring Security",
  "description": "Add JWT authentication to the TaskManager API",
  "status": "PENDING",
  "userId": 1
}
```

Response (`201 Created`):

```json
{
  "id": 1,
  "title": "Learn Spring Security",
  "description": "Add JWT authentication to the TaskManager API",
  "status": "PENDING",
  "userId": 1
}
```

`title` is required and must be 3-100 characters; `description` is optional (max 500 characters); `status` and `userId` are required, and the user must already exist.

## Getting Started

### Prerequisites

- Java 21 or later
- Maven (or use the included Maven Wrapper, `./mvnw`)

### Run locally

```bash
git clone https://github.com/muvesh580-sudo/taskmanager-API.git
cd taskmanager-API
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run` instead.

The API starts on `http://localhost:8080`. Try it with:

```bash
curl http://localhost:8080/api/v1/hello
```

### H2 Console

The app uses an in-memory H2 database, so data is reset on every restart. While the app is running, open `http://localhost:8080/h2-console` and connect with:

- JDBC URL: `jdbc:h2:mem:taskdb`
- Username: `sa`
- Password: *(leave blank)*

## Project Structure

```text
src/main/java/com/muvesh/taskmanager/
|-- controller/    # REST controllers (TaskController, UserController)
|-- service/       # Service interfaces and implementations
|-- repository/    # Spring Data JPA repositories
|-- entity/        # JPA entities (User, Task) and TaskStatus enum
|-- dto/           # Request/response DTOs
`-- exception/     # Custom exceptions and global exception handler
```

## Roadmap

Planned / in progress - not yet implemented:

- [ ] Spring Security with JWT authentication and password hashing
- [ ] Wire user DTOs into the user endpoints
- [ ] PostgreSQL instead of in-memory H2
- [ ] Unit and integration tests
- [ ] Swagger / OpenAPI documentation
- [ ] Docker support and deployment

## Author

**Uvesh**

- GitHub: [github.com/muvesh580-sudo](https://github.com/muvesh580-sudo)
- Portfolio: [mohd-uvesh.vercel.app](https://mohd-uvesh.vercel.app)
