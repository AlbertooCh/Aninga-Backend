# Aninga Backend

**Aninga** is a backend API for a personal anime and manga tracking platform built with **Spring Boot**.

The project aims to provide a clean, maintainable and scalable REST API that allows users to manage their anime and manga lists, track their progress, rate entries and, in future iterations, receive personalized recommendations using data from the external **Jikan API**.

> This project is currently under active development and is being built as a personal backend-focused portfolio project.

---

## Overview

Aninga is designed as more than a basic CRUD application. The main goal is to build a realistic backend project using Java and Spring Boot while applying good development practices such as modular structure, DTO-based responses, authentication, external API integration, testing and documentation.

The application will allow users to:

* Create an account and log in.
* Manage their anime and manga tracking lists.
* Store progress, ratings, favorites and personal notes.
* Search anime and manga using the Jikan API.
* Receive recommendations based on their preferences and completed entries.

---

## Current Status

The project is currently in an early development stage.

### Implemented

* Initial Spring Boot backend structure.
* User domain model.
* User registration.
* User login.
* Password encryption with BCrypt.
* Basic Spring Security configuration.
* Separation between authentication and user modules.
* DTO-based API responses.
* Centralized exception handling.
* PostgreSQL-compatible persistence with Spring Data JPA.

### In Progress / Planned

* JWT access token authentication.
* Refresh token flow.
* Authenticated `/me` endpoint.
* Anime and manga tracking model.
* Integration with the Jikan API.
* Unit and integration tests.
* OpenAPI/Swagger documentation.
* Docker Compose setup.
* GitHub Actions CI workflow.

---

## Tech Stack

| Area             | Technology                         |
| ---------------- | ---------------------------------- |
| Language         | Java 17+                           |
| Framework        | Spring Boot 3.x                    |
| Persistence      | Spring Data JPA                    |
| Database         | PostgreSQL                         |
| Security         | Spring Security                    |
| Password Hashing | BCrypt                             |
| Build Tool       | Maven                              |
| External API     | Jikan API v4                       |
| Testing          | JUnit 5, Mockito, Spring Boot Test |
| Documentation    | OpenAPI / Swagger planned          |

---

## Architecture

The project follows a modular structure organized by domain and feature instead of grouping everything only by technical layer.

Current structure:

```text
src/main/java/com/aninga/backend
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

This structure keeps each feature isolated while preserving a clear separation between controllers, services, repositories, DTOs and models.

---

## Current API Endpoints

### Authentication

#### Register User

```http
POST /api/auth/register
```

Request body:

```json
{
  "username": "AningaUser",
  "email": "user@example.com",
  "password": "password123"
}
```

Example response:

```json
{
  "id": "d92daf9f-c7a2-4cc5-89f8-fa5f8d020bb4",
  "username": "AningaUser",
  "email": "user@example.com",
  "role": "USER"
}
```

#### Login User

```http
POST /api/auth/login
```

Request body:

```json
{
  "username": "AningaUser",
  "password": "password123"
}
```

Example response:

```json
{
  "id": "d92daf9f-c7a2-4cc5-89f8-fa5f8d020bb4",
  "username": "AningaUser",
  "email": "user@example.com",
  "role": "USER"
}
```

> JWT authentication is planned. At the moment, login validates credentials and returns the authenticated user data.

---

## Domain Model

### Current User Model

The currently implemented domain is focused on users and authentication.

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

Passwords are securely stored using BCrypt hashing.

---

### Planned Media Model

Future versions will introduce a common media model for both anime and manga.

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

The `malId` field will reference the external MyAnimeList identifier obtained through the Jikan API.

---

### Planned User Tracking Model

User tracking will be handled through an intermediate entity instead of a simple many-to-many relationship.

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

This design allows each user to store personal tracking data such as progress, status, rating, favorites and notes for each anime or manga entry.

---

## Planned Features

### Authentication

* JWT access token generation.
* Refresh token persistence.
* Logout and token revocation.
* Authenticated user endpoint: `/api/users/me`.

### Anime and Manga Tracking

* Search anime and manga through the Jikan API.
* Add anime or manga to a personal list.
* Update tracking status.
* Update progress.
* Rate anime or manga.
* Mark entries as favorites.
* Remove entries from the user list.

### Recommendations

* Basic recommendations based on user ratings.
* Recommendations based on genres and completed entries.
* Explanation of why an item is recommended.

### Quality and Tooling

* Unit tests for services.
* Repository tests.
* Controller tests with MockMvc.
* Integration tests for complete user flows.
* OpenAPI/Swagger documentation.
* Docker Compose for backend and database.
* GitHub Actions for automated testing.

---

## Requirements

Before running the project, make sure you have:

* Java 17 or higher.
* Maven 3.x.
* PostgreSQL.
* Git.

---

## Configuration

Database connection values should be configured in `application.properties` or `application.yml`.

Example configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/aninga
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
git clone https://github.com/your-username/aninga-backend.git
cd aninga-backend
```

Run the project:

```bash
mvn spring-boot:run
```

Or build it first:

```bash
mvn clean install
```

Then run the generated JAR file:

```bash
java -jar target/aninga-backend-0.0.1-SNAPSHOT.jar
```

---

## Testing

Tests are planned as part of the project development.

The intended testing strategy includes:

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
feature/user-profile
feature/jikan-client
feature/media-tracking
feature/tests-auth
```

Commit messages follow a simplified Conventional Commits format:

```text
feat: add initial auth and user modules
fix: handle invalid login credentials
refactor: reorganize user package structure
test: add auth service unit tests
docs: update README
```

---

## External API

Aninga will use the **Jikan API v4**, an unofficial MyAnimeList API, to retrieve anime and manga data.

Planned use cases:

* Search anime by title.
* Search manga by title.
* Retrieve anime details.
* Retrieve manga details.
* Store only the required internal data for tracking and recommendations.

The backend will avoid duplicating the full external API response and will persist only the data required by the application domain.

---

## Roadmap

### Phase 1 — Authentication and User Management

* User registration.
* User login.
* Password encryption.
* JWT authentication.
* Authenticated user profile endpoint.

### Phase 2 — Media and Tracking

* Media entity.
* Anime/manga search through Jikan.
* User media list.
* Tracking status and progress.
* Ratings, favorites and notes.

### Phase 3 — Quality and Tooling

* Unit tests.
* Integration tests.
* Swagger documentation.
* Docker Compose setup.
* CI workflow with GitHub Actions.

### Phase 4 — Recommendations

* Genre-based recommendations.
* Rating-based recommendations.
* Simple explanation for recommended entries.

---

## License

This project is licensed under the MIT License.

See the `LICENSE` file for more details.
