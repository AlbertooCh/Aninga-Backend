# HermoTracker Backend

Backend API for **HermoTracker**, a personal anime and manga tracking platform built with **Spring Boot**.

The goal of this project is to provide a clean, maintainable and scalable REST API that allows users to manage their anime/manga lists, track their progress, rate entries and, in future iterations, receive recommendations using data from the external **Jikan API**.

---

## Current Status

This project is currently in an early development stage.

Implemented so far:

- Initial Spring Boot backend structure
- User domain model
- User registration
- User login
- Password encryption with BCrypt
- Basic Spring Security configuration
- Separation between authentication and user modules
- DTO-based API responses
- Centralized exception handling
- PostgreSQL-compatible persistence with Spring Data JPA

Planned next steps:

- JWT access token authentication
- Refresh token flow
- Authenticated `/me` endpoint
- Anime and manga tracking model
- Integration with Jikan API
- Unit and integration tests
- OpenAPI/Swagger documentation
- Docker Compose setup
- GitHub Actions CI workflow

---

## Project Goals

HermoTracker is intended to be more than a simple CRUD project. The main goals are:

- Build a real-world backend using Java and Spring Boot.
- Practice clean backend architecture and separation of responsibilities.
- Implement authentication and authorization properly.
- Consume an external API and adapt its data to an internal domain model.
- Design a tracking system for anime and manga lists.
- Add tests and documentation as part of the development workflow.
- Use Git branches and commits in a professional way.

---

## Tech Stack

| Area | Technology |
|---|---|
| Language | Java 17+ |
| Framework | Spring Boot 3.x |
| Persistence | Spring Data JPA |
| Database | PostgreSQL |
| Security | Spring Security |
| Password Hashing | BCrypt |
| Build Tool | Maven |
| External API | Jikan API v4 |
| Testing | JUnit 5, Mockito, Spring Boot Test |
| Documentation | OpenAPI/Swagger planned |

---

## Architecture

The project follows a modular structure organized by domain/feature instead of grouping everything only by technical layer.

Current structure:

```text
src/main/java/com/hermo/hermotracker_backend
├── auth
│   ├── controller
│   ├── dto
│   └── service
│
├── user
│   ├── controller
│   ├── dto
│   ├── mapper
│   ├── model
│   ├── repository
│   └── service
│
├── common
│   ├── dto
│   └── exceptions
│
└── config
```

This structure keeps each feature isolated while still preserving a clear separation between controllers, services, repositories, DTOs and models.

### Layer Responsibilities

#### Controllers

Expose REST endpoints and handle HTTP requests/responses.

#### Services

Contain business logic, validations and coordination between repositories, mappers and external clients.

#### Repositories

Provide database access through Spring Data JPA.

#### DTOs

Avoid exposing internal JPA entities directly through the API.

#### Mappers

Convert domain entities into API response DTOs.

#### Common

Contains shared exceptions, error responses and cross-cutting utilities.

---

## Current API Endpoints

### Authentication

#### Register user

```http
POST /api/auth/register
```

Request body:

```json
{
  "username": "HermoUser",
  "email": "user@example.com",
  "password": "password123"
}
```

Example response:

```json
{
  "id": "d92daf9f-c7a2-4cc5-89f8-fa5f8d020bb4",
  "username": "HermoUser",
  "email": "user@example.com",
  "role": "USER"
}
```

#### Login user

```http
POST /api/auth/login
```

Request body:

```json
{
  "username": "HermoUser",
  "password": "password123"
}
```

Example response:

```json
{
  "id": "d92daf9f-c7a2-4cc5-89f8-fa5f8d020bb4",
  "username": "HermoUser",
  "email": "user@example.com",
  "role": "USER"
}
```

> JWT authentication is planned. At the moment, login validates credentials and returns the authenticated user data.

---

## Domain Model

### Current Model

The current implemented domain is focused on users and authentication.

Main user fields:

```text
User
- id
- username
- email
- password
- role
- deleted
- publicProfile
- profileImageUrl
- description
- createdAt
- updatedAt
```

The password is stored encrypted using BCrypt.

### Planned Domain Model

Future versions will introduce a common media model for both anime and manga:

```text
Media
- id
- malId
- mediaType
- title
- imageUrl
- synopsis
- score
- episodes
- chapters
```

User tracking will be handled through an intermediate entity:

```text
UserMediaEntry
- id
- user
- media
- status
- progress
- score
- favorite
- notes
- startedAt
- completedAt
```

This avoids using a simple many-to-many relationship and allows storing user-specific metadata such as progress, status, rating and personal notes.

---

## Planned Features

### Authentication

- JWT access token generation
- Refresh token persistence
- Logout and token revocation
- Authenticated user endpoint: `/api/users/me`

### Anime/Manga Tracking

- Search anime and manga through Jikan API
- Add anime/manga to personal list
- Update tracking status
- Update progress
- Rate anime/manga
- Mark entries as favorite
- Remove entries from list

### Recommendations

- Basic recommendations based on user ratings
- Recommendations based on genres and completed entries
- Explanation of why an item is recommended

### Quality and Tooling

- Unit tests for services
- Repository tests
- Controller tests with MockMvc
- Integration tests for complete flows
- OpenAPI/Swagger documentation
- Docker Compose for backend + database
- GitHub Actions for automated testing

---

## Requirements

Before running the project, make sure you have:

- Java 17 or higher
- Maven 3.x
- PostgreSQL database
- Git

---

## Configuration

Database connection values should be configured in `application.properties` or `application.yml`.

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/hermotracker
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

During early development, `ddl-auto=update` can be useful.

For a more production-like setup, database migrations with Flyway or Liquibase should be used instead.

---

## Running the Project

Clone the repository:

```bash
git clone https://github.com/your-username/hermotracker-backend.git
cd hermotracker-backend
```

Run the project:

```bash
mvn spring-boot:run
```

Or build it first:

```bash
mvn clean install
```

Then run:

```bash
java -jar target/hermotracker-backend-0.0.1-SNAPSHOT.jar
```

---

## Testing

Tests are planned as part of the project development.

The intended testing strategy is:

```text
Unit tests
- AuthService
- UserService
- Future TrackingService

Repository tests
- UserRepository
- Future MediaRepository
- Future UserMediaEntryRepository

Controller tests
- AuthController
- Future UserController
- Future TrackingController

Integration tests
- Register -> Login -> Authenticated request
- Add media to list -> Update progress -> Retrieve list
```

Run tests with:

```bash
mvn test
```

---

## Git Workflow

The project will follow a simple branch-based workflow:

```text
main
develop
feature/*
```

Recommended usage:

```text
main      -> stable versions
develop   -> integration branch
feature/* -> isolated feature development
```

Example feature branches:

```text
feature/jwt-auth
feature/user-profile
feature/jikan-client
feature/media-tracking
feature/tests-auth
```

Commit style follows a simplified Conventional Commits format:

```text
feat: add initial auth and user modules
fix: handle invalid login credentials
refactor: reorganize user package structure
test: add auth service unit tests
docs: update README
```

---

## External API

HermoTracker will use the **Jikan API v4**, an unofficial MyAnimeList API, to retrieve anime and manga data.

Planned use cases:

- Search anime by title
- Search manga by title
- Retrieve anime details
- Retrieve manga details
- Store only relevant internal data in the local database

The backend will avoid duplicating the full external API response and will only persist the data required for user tracking and recommendations.

---

## License

This project is licensed under the MIT License.

See the `LICENSE` file for more details.