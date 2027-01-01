# TaskManager API

RESTful Task Management API built with Java and Spring Boot.

A layered backend project for user registration and login, and for managing each user's tasks — with DTO-based request/response handling, bean validation, BCrypt password hashing, pagination, sorting, and structured error responses. Built to learn backend engineering by implementing it step by step.

## Tech Stack

- Java 21
- Spring Boot 4.2.0 (Spring Web MVC)
- Spring Data JPA / Hibernate
- Bean Validation (Jakarta Validation)
- Spring Security Crypto — BCrypt password hashing only; full Spring Security configuration and JWT are not implemented yet
- H2 file-based database (persistent, with H2 Console)
- Maven (Maven Wrapper included)
- Postman for manual API testing

## Features

- User registration and login APIs
- Passwords hashed with BCrypt during registration and verified with `BCryptPasswordEncoder.matches()` during login
- Passwords are never exposed in API responses — `UserDto` contains only `id`, `name`, and `email`
- Wrong login password returns HTTP `401 Unauthorized` through a custom `InvalidCredentialsException`
- Task CRUD: create, read, update (PUT), partial update (PATCH), and delete tasks
- Paginated task listing with sorting
- List all tasks belonging to a specific user
- One-to-many relationship between `User` and `Task` (JPA/Hibernate)
- Request/response DTOs, so entities are not exposed directly
- Bean validation on task creation (`@NotBlank`, `@Size`)
- Global exception handling with structured error responses: validation errors (`400`), resource not found (`404`), and invalid credentials (`401`)
- Persistent file-based H2 database — data survives application restarts

## API Endpoints

Base URL (local): `http://localhost:8080`

### Users

| Method | Path | Description |
| --- | --- | --- |
| POST | `/api/v1/users` | Register a new user (password stored BCrypt-hashed) |
| POST | `/api/v1/users/login` | Log in with email and password |
| GET | `/api/v1/users/{id}` | Get a user by ID |
| GET | `/api/v1/users/{id}/tasks` | List all tasks belonging to a user |

### Tasks

| Method | Path | Description |
| --- | --- | --- |
| GET | `/api/v1/hello` | Simple health/hello check |
| POST | `/api/v1/tasks` | Create a new task |
| GET | `/api/v1/tasks` | List tasks with pagination and sorting |
| GET | `/api/v1/tasks/{id}` | Get a task by ID |
| PUT | `/api/v1/tasks/{id}` | Update a task |
| PATCH | `/api/v1/tasks/{id}` | Partially update a task (title, description, and/or status) |
| DELETE | `/api/v1/tasks/{id}` | Delete a task |

Query parameters for `GET /api/v1/tasks` (all optional, Spring Data `Pageable`): `page` (default `0`), `size` (default `10`), and `sort` (for example `sort=id,desc`).

## Examples

### Register a user

Request:

```
POST /api/v1/users
Content-Type: application/json
```

```json
{
  "name": "Uvesh",
  "email": "uvesh@example.com",
  "password": "your-password"
}
```

Response:

```json
{
  "id": 1,
  "name": "Uvesh",
  "email": "uvesh@example.com"
}
```

The password is stored only as a BCrypt hash and is never returned in the response.

### Log in

```
POST /api/v1/users/login
Content-Type: application/json
```

```json
{
  "email": "uvesh@example.com",
  "password": "your-password"
}
```

A correct password returns the user details (`id`, `name`, `email`). A wrong password returns `401 Unauthorized` with a structured error response.

### Create a task

Request:

```
POST /api/v1/tasks
Content-Type: application/json
```

```json
{
  "title": "Learn Spring Security",
  "description": "Understand the Security Filter Chain",
  "status": "PENDING",
  "userId": 1
}
```

Response (`201 Created`):

```json
{
  "id": 1,
  "title": "Learn Spring Security",
  "description": "Understand the Security Filter Chain",
  "status": "PENDING",
  "userId": 1
}
```

`title` is required and must contain at least 3 characters; `description` and `status` are required, and the `userId` must belong to an existing user.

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

The app uses a persistent file-based H2 database (`./data/taskdb`), so data is kept across application restarts. While the app is running, open `http://localhost:8080/h2-console` and connect with:

- JDBC URL: `jdbc:h2:file:./data/taskdb`
- Username: `sa`
- Password: *(leave blank)*

## Project Structure

```
src/main/java/com/muvesh/taskmanager/
|-- controller/    # REST controllers (TaskController, UserController)
|-- service/       # Service layer (TaskService, UserService)
|-- repository/    # Spring Data JPA repositories
|-- entity/        # JPA entities (User, Task)
|-- dto/           # Request/response DTOs
`-- exception/     # Custom exceptions and global exception handler
```

## Roadmap

Currently learning Spring Security fundamentals (authentication vs authorization done; the Security Filter Chain is next).

Planned / in progress — not yet implemented:

- Spring Security configuration
- JWT authentication (token generation, validation, and authentication filter)
- Securing protected endpoints and task-ownership authorization
- Task search and status filtering
- Validation on user registration and login requests
- PostgreSQL instead of H2
- Unit and integration tests (JUnit 5, Mockito)
- Swagger / OpenAPI documentation
- Docker support and deployment

## Author

**Uvesh**

- GitHub: https://github.com/muvesh580-sudo
- Portfolio: https://mohd-uvesh.vercel.app
