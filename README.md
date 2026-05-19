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
- JWT access token authentication
- Protected authenticated user endpoint: `/api/users/me`
- Basic Spring Security configuration using stateless authentication
- Separation between authentication and user modules
- DTO-based API responses
- Centralized exception handling
- PostgreSQL-compatible persistence with Spring Data JPA
- Unit tests for the authentication service

Planned next steps:

- Anime and manga tracking domain model
- Media tracking endpoints
- Integration with Jikan API
- Refresh token flow
- Logout and token revocation
- Additional unit tests
- Controller tests with MockMvc
- Integration tests for complete authentication and tracking flows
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
| Security | Spring Security, JWT |
| Password Hashing | BCrypt |
| Build Tool | Maven |
| External API | Jikan API v4 planned |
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
│   ├── jwt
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

Test structure:

```text
src/test/java/com/hermo/hermotracker_backend
└── auth
    └── service
        └── AuthServiceTest
```

This structure keeps each feature isolated while still preserving a clear separation between controllers, services, repositories, DTOs and models.

### Layer Responsibilities

#### Controllers

Expose REST endpoints and handle HTTP requests/responses.

#### Services

Contain business logic, validations and coordination between repositories, mappers, security utilities and future external clients.

#### Repositories

Provide database access through Spring Data JPA.

#### DTOs

Avoid exposing internal JPA entities directly through the API.

#### Mappers

Convert domain entities into API response DTOs.

#### Common

Contains shared exceptions, error responses and cross-cutting utilities.

#### JWT

Contains the configuration and service logic required to generate and validate JWT access tokens.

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
  "access_token": "eyJhbGciOiJIUzI1NiJ9...",
  "token_type": "Bearer",
  "user": {
    "id": "d92daf9f-c7a2-4cc5-89f8-fa5f8d020bb4",
    "username": "HermoUser",
    "email": "user@example.com",
    "role": "USER"
  }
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
  "access_token": "eyJhbGciOiJIUzI1NiJ9...",
  "token_type": "Bearer",
  "user": {
    "id": "d92daf9f-c7a2-4cc5-89f8-fa5f8d020bb4",
    "username": "HermoUser",
    "email": "user@example.com",
    "role": "USER"
  }
}
```

### Users

#### Get authenticated user

```http
GET /api/users/me
```

This endpoint requires a valid JWT access token.

Authorization header:

```http
Authorization: Bearer <access_token>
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

Expected behavior:

```text
Without token        -> 401 Unauthorized
With invalid token   -> 401 Unauthorized
With valid token     -> 200 OK
```

---

## Authentication Flow

The current authentication flow is based on stateless JWT access tokens.

```text
1. The user registers or logs in.
2. The backend validates the credentials.
3. The backend generates a signed JWT access token.
4. The client sends the token in future requests using the Authorization header.
5. Spring Security validates the token before allowing access to protected endpoints.
```

Current JWT contents include:

```text
subject -> username
userId  -> internal user UUID
role    -> user role
issuer  -> HermoTracker
issuedAt
expiresAt
```

Sensitive information such as passwords is never included in the token.

Refresh tokens and logout/token revocation are planned for a future iteration.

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

Implemented:

- User registration
- User login
- JWT access token generation
- Stateless protected endpoint access
- Authenticated user endpoint: `/api/users/me`

Planned:

- Refresh token persistence
- Logout and token revocation
- Token rotation
- More complete authorization rules

### Anime/Manga Tracking

Planned:

- Search anime and manga through Jikan API
- Add anime/manga to personal list
- Update tracking status
- Update progress
- Rate anime/manga
- Mark entries as favorite
- Remove entries from list
- Filter list by media type and status

### Recommendations

Planned:

- Basic recommendations based on user ratings
- Recommendations based on genres and completed entries
- Explanation of why an item is recommended

### Quality and Tooling

Implemented:

- Unit tests for `AuthService`

Planned:

- Additional service unit tests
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

Database connection values and JWT configuration should be configured in `application.properties`, `application.yml` or through environment variables.

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/hermotracker
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

app.jwt.secret=${JWT_SECRET}
app.jwt.issuer=HermoTracker
app.jwt.expiration-minutes=60
```

The `JWT_SECRET` value should be provided as an environment variable and should not be committed to the repository.

During early development, `ddl-auto=update` can be useful.

For a more production-like setup, database migrations with Flyway or Liquibase should be used instead.

---

## Running the Project

Clone the repository:

```bash
git clone https://github.com/your-username/hermotracker-backend.git
cd hermotracker-backend
```

Make sure the required environment variables are configured.

Example:

```bash
JWT_SECRET=your-long-local-development-secret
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

The project currently includes unit tests for the authentication service.

Current tested cases include:

```text
AuthService
- Register returns an authentication response when the user does not exist
- Register fails when the username already exists
- Register fails when the email already exists
- Login returns an authentication response when credentials are valid
- Login fails when the username does not exist
- Login fails when the password is invalid
```

Planned testing strategy:

```text
Unit tests
- AuthService
- UserService
- Future TrackingService
- Future JikanService

Repository tests
- UserRepository
- Future MediaRepository
- Future UserMediaEntryRepository

Controller tests
- AuthController
- UserController
- Future TrackingController

Integration tests
- Register -> Login -> Authenticated request
- Add media to list -> Update progress -> Retrieve list
```

Run tests with:

```bash
mvn test
```

Recommended workflow:

```text
Before merging a feature branch into develop, all tests should pass.
Before merging develop into main, all tests should pass.
```

---

## Git Workflow

The project follows a simple branch-based workflow:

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
feature/auth-tests
feature/user-profile
feature/jikan-client
feature/media-tracking
```

Commit style follows a simplified Conventional Commits format:

```text
feat: add initial auth and user modules
feat(auth): add JWT authentication
test(auth): add auth service unit tests
fix: handle invalid login credentials
refactor: reorganize user package structure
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

## Next Development Milestone

The next major milestone is the tracking domain.

Planned work:

```text
1. Create Media entity
2. Create MediaType enum
3. Create UserMediaEntry entity
4. Create TrackingStatus enum
5. Create repositories and DTOs
6. Create basic tracking endpoints
7. Connect tracking with authenticated users
8. Integrate Jikan API after the local tracking model is stable
```

The goal of the next milestone is:

```text
An authenticated user can add an anime/manga entry to their list and retrieve their own list.
```

---

## License

This project is licensed under the MIT License.

See the `LICENSE` file for more details.
