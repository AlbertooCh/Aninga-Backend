# Aninga Backend

**Aninga** is a backend API for a personal anime and manga tracking platform built with **Spring Boot**.

The project provides a REST API that allows users to create an account, authenticate, search anime and manga through the external **Jikan API**, and manage a personal tracking list with progress, ratings, favorites and notes.

> This project is currently under active development and is being built as a backend-focused personal portfolio project.

---

## Overview

Aninga is designed as more than a basic CRUD application. The goal is to build a realistic backend project using Java and Spring Boot while applying good development practices such as modular architecture, DTO-based communication, JWT authentication, external API integration, testing and documentation.

The application allows users to:

* Create an account and log in.
* Authenticate using JWT access tokens.
* Retrieve their authenticated user profile.
* Search anime and manga using Jikan API data.
* Add anime or manga entries to their personal tracking list.
* Store progress, tracking status, ratings, favorites and personal notes.
* Update and delete tracking entries.
* Build a foundation for future personalized recommendations.

---

## Current Status

The project is currently in an early but functional development stage.

### Implemented

* Initial Spring Boot backend structure.
* Modular organization by feature/domain.
* User domain model.
* User registration.
* User login.
* Password encryption with BCrypt.
* JWT access token authentication.
* Stateless Spring Security configuration.
* Authenticated `/api/users/me` endpoint.
* Separation between authentication and user modules.
* Media and genre domain models.
* Anime and manga search through the Jikan API.
* Local media persistence based on user interaction.
* User media tracking model.
* Add anime/manga to a personal list.
* Retrieve the authenticated user's tracking list.
* Update tracking entries.
* Delete tracking entries.
* Duplicate tracking prevention.
* DTO-based API responses.
* Centralized exception handling.
* PostgreSQL-compatible persistence with Spring Data JPA.
* Basic unit tests for authentication service.

### In Progress / Planned

* Frontend integration with React.
* More complete frontend user flows.
* Refresh token flow.
* Logout and token revocation.
* More unit and integration tests.
* OpenAPI/Swagger documentation.
* Docker Compose setup.
* GitHub Actions CI workflow.
* Recommendation system.

---

## Tech Stack

| Area             | Technology                         |
| ---------------- | ---------------------------------- |
| Language         | Java 17+                           |
| Framework        | Spring Boot 3.x                    |
| Persistence      | Spring Data JPA                    |
| Database         | PostgreSQL                         |
| Security         | Spring Security, JWT               |
| Password Hashing | BCrypt                             |
| Build Tool       | Maven                              |
| External API     | Jikan API v4                       |
| Testing          | JUnit 5, Mockito, Spring Boot Test |
| Documentation    | OpenAPI / Swagger planned          |

---

## Architecture

The project follows a modular structure organized by feature/domain instead of grouping everything only by technical layer.

Current structure:

```text
src/main/java/com/aninga/aninga_backend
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
├── media
│   ├── dto
│   ├── mapper
│   ├── model
│   ├── repository
│   └── service
│
├── tracking
│   ├── controller
│   ├── dto
│   ├── mapper
│   ├── model
│   ├── repository
│   └── service
│
├── jikan
│   ├── client
│   ├── controller
│   ├── dto
│   └── service
│
├── common
│   ├── dto
│   └── exceptions
│
└── config
```

This structure keeps each feature isolated while preserving a clear separation between controllers, services, repositories, DTOs, mappers and models.

---

## Design Decisions

### Feature-Based Modular Structure

The project is organized around business features such as `auth`, `user`, `media`, `tracking` and `jikan`.

This decision keeps related classes close together and makes the project easier to navigate as it grows. Instead of having large global folders such as `controllers`, `services` and `repositories`, each feature owns its own layers.

Example:

```text
tracking
├── controller
├── dto
├── mapper
├── model
├── repository
└── service
```

This approach makes it easier to extend a specific feature without affecting unrelated parts of the system.

---

### DTO-Based API Communication

The API does not expose JPA entities directly.

Instead, request and response DTOs are used to control what data enters and leaves the backend.

This provides several benefits:

* Prevents leaking internal persistence details.
* Avoids serialization issues with JPA relationships.
* Keeps API responses stable even if internal entities change.
* Allows different models for creation, update and response operations.

Example:

```text
User entity       -> internal persistence model
UserResponseDTO   -> public API response
```

---

### Authentication Separated from User Management

Authentication logic is handled in the `auth` module, while user-related domain operations are kept in the `user` module.

This separation avoids mixing responsibilities:

```text
auth -> register, login, token generation
user -> user profile, user lookup, user response mapping
```

This makes the authentication flow easier to maintain and prepares the project for future features such as refresh tokens, logout and account management.

---

### Stateless JWT Authentication

The backend uses JWT access tokens for authentication.

After a successful login or registration, the backend returns an access token. The client sends this token in future protected requests using the `Authorization` header:

```http
Authorization: Bearer <access_token>
```

Spring Security validates the token before allowing access to protected endpoints.

Current protected endpoints include:

```text
/api/users/me
/api/tracking/**
```

Public endpoints include:

```text
/api/auth/**
/api/jikan/**
/api/media/**
```

This design keeps the backend stateless and avoids server-side session storage.

---

### Local Media Storage as a Cache

Aninga does not store the entire anime and manga catalog locally.

Instead, the local database only stores media entries that become relevant through user interaction.

The intended flow is:

```text
User searches anime/manga
        ↓
Backend queries Jikan API
        ↓
User adds an entry to their list
        ↓
Backend stores a local Media snapshot if it does not already exist
        ↓
Tracking entry is created for that user
```

This avoids duplicating the full external catalog and keeps the database focused on the data actually used by the application.

---

### Jikan Integration Encapsulated in Its Own Module

The Jikan integration is isolated in its own module.

```text
jikan
├── client
├── dto
└── service
```

The `JikanClient` is responsible for HTTP communication with the external API.

The `JikanService` coordinates the received data and provides it to the rest of the application.

This design keeps external API concerns separated from the internal domain model. If the external data source changes in the future, the impact on the rest of the application should be limited.

---

### Media and Tracking Are Separate Concepts

The project separates general media data from user-specific tracking data.

`Media` represents the anime or manga itself:

```text
Media
- malId
- mediaType
- title
- titleEnglish
- imageUrl
- chapters
- status
- averageScore
- synopsis
- season
- year
- genres
```

`UserMediaEntry` represents a user's relationship with that media:

```text
UserMediaEntry
- user
- media
- trackingStatus
- progress
- userScore
- favorite
- notes
- startedAt
- completedAt
```

This design avoids a simple many-to-many relationship and allows storing personal metadata per user and media entry.

For example, two users can track the same anime with different statuses, progress values, notes and scores.

---

### Genre Normalization

Genres are stored as separate entities and connected to media using a many-to-many relationship.

This avoids storing genres as plain text inside the media table and makes future features easier, such as:

* filtering by genre,
* recommendation logic based on genre preferences,
* statistics by genre,
* avoiding duplicated genre names.

---

### Duplicate Tracking Prevention

The tracking model prevents the same user from adding the same media entry multiple times.

This is enforced through the tracking logic and can also be reinforced at database level with a unique constraint over:

```text
user_id + media_id
```

If a user tries to add the same anime or manga twice, the backend returns a conflict response instead of creating a duplicate entry.

---

### Public Search, Protected Tracking

Searching anime and manga is treated as a public operation.

Managing a personal list is treated as a protected operation.

This distinction keeps the user experience natural:

```text
Anyone can search media.
Only authenticated users can save, update or delete tracking entries.
```

This also keeps the API security model simple and aligned with the product behavior.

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
  "access_token": "eyJhbGciOiJIUzI1NiJ9...",
  "token_type": "Bearer",
  "user": {
    "id": "d92daf9f-c7a2-4cc5-89f8-fa5f8d020bb4",
    "username": "AningaUser",
    "email": "user@example.com",
    "role": "USER"
  }
}
```

---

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
  "access_token": "eyJhbGciOiJIUzI1NiJ9...",
  "token_type": "Bearer",
  "user": {
    "id": "d92daf9f-c7a2-4cc5-89f8-fa5f8d020bb4",
    "username": "AningaUser",
    "email": "user@example.com",
    "role": "USER"
  }
}
```

---

### Users

#### Get Authenticated User

```http
GET /api/users/me
```

Requires:

```http
Authorization: Bearer <access_token>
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

---

### Jikan / Media Search

#### Search Anime

```http
GET /api/jikan/anime/search?q=steins gate
```

#### Search Manga

```http
GET /api/jikan/manga/search?q=berserk
```

#### Get Anime Details

```http
GET /api/jikan/anime/{malId}
```

#### Get Manga Details

```http
GET /api/jikan/manga/{malId}
```

These endpoints currently expose simplified Jikan data through the backend. They may later be moved behind a more domain-oriented `/api/media` endpoint.

---

### Tracking

#### Add Media to User List

```http
POST /api/tracking
```

Requires authentication.

Request body:

```json
{
  "malId": 9253,
  "mediaType": "ANIME",
  "trackingStatus": "PLANNED",
  "progress": 0,
  "userScore": null,
  "favorite": false,
  "notes": "Pending"
}
```

The backend will:

```text
1. Identify the authenticated user from the JWT.
2. Check whether the media already exists locally.
3. If it does not exist, fetch the media data from Jikan.
4. Store a local media snapshot.
5. Create a tracking entry for the authenticated user.
```

---

#### Get User Tracking List

```http
GET /api/tracking/me
```

Requires authentication.

Returns the authenticated user's tracking list.

---

#### Update Tracking Entry

```http
PATCH /api/tracking/{entryId}
```

Requires authentication.

Example request body:

```json
{
  "trackingStatus": "IN_PROGRESS",
  "progress": 5,
  "userScore": 8.5,
  "favorite": true,
  "notes": "Really enjoying it so far"
}
```

Only the owner of the entry can update it.

---

#### Delete Tracking Entry

```http
DELETE /api/tracking/{entryId}
```

Requires authentication.

Only the owner of the entry can delete it.

---

## Domain Model

### User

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

Passwords are stored using BCrypt hashing.

---

### Media

```text
Media
- id
- malId
- mediaType
- title
- titleEnglish
- imageUrl
- chapters
- status
- averageScore
- synopsis
- season
- year
- genres
- createdAt
- updatedAt
```

The `malId` field references the external MyAnimeList identifier obtained through the Jikan API.

The `chapters` field is used as a generic progress unit:

```text
ANIME -> episodes
MANGA -> chapters
```

The frontend can display the appropriate label depending on the media type.

---

### Genre

```text
Genre
- id
- name
```

Genres are associated with media through a many-to-many relationship.

---

### UserMediaEntry

```text
UserMediaEntry
- id
- user
- media
- trackingStatus
- progress
- userScore
- favorite
- notes
- startedAt
- completedAt
- createdAt
- updatedAt
```

This entity stores user-specific tracking data for each media entry.

---

## Requirements

Before running the project, make sure you have:

* Java 17 or higher.
* Maven 3.x.
* PostgreSQL.
* Git.

---

## Configuration

Database connection values and JWT configuration should be configured in `application.properties`, `application.yml` or environment variables.

Example configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/aninga
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

app.jwt.secret=${JWT_SECRET}
app.jwt.issuer=Aninga
app.jwt.expiration-minutes=60
```

The JWT secret should not be committed to the repository.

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

Planned testing strategy includes:

```text
Unit tests
- AuthService
- UserService
- TrackingService
- MediaService

Repository tests
- UserRepository
- MediaRepository
- UserMediaEntryRepository

Controller tests
- AuthController
- UserController
- TrackingController

Integration tests
- Register -> Login -> Authenticated request
- Search media -> Add to list -> Update progress -> Retrieve list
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

Commit messages follow a simplified Conventional Commits format:

```text
feat: add initial auth and user modules
feat(auth): add JWT authentication
feat(tracking): add media tracking with Jikan integration
fix: handle invalid login credentials
refactor: reorganize package structure
test: add auth service unit tests
docs: update README
```

---

## External API

Aninga uses the **Jikan API v4**, an unofficial MyAnimeList API, to retrieve anime and manga data.

Current use cases:

* Search anime by title.
* Search manga by title.
* Retrieve anime details.
* Retrieve manga details.
* Store only the required internal data for tracking and recommendations.

The backend avoids duplicating the full external API response and persists only the data required by the application domain.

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
* Genre entity.
* Anime/manga search through Jikan.
* User media list.
* Tracking status and progress.
* Ratings, favorites and notes.
* Update and delete tracking entries.

### Phase 3 — Frontend

* React frontend.
* Login and registration pages.
* Search page.
* Personal list page.
* Tracking update UI.
* Basic responsive design.

### Phase 4 — Quality and Tooling

* Additional unit tests.
* Integration tests.
* Swagger documentation.
* Docker Compose setup.
* CI workflow with GitHub Actions.

### Phase 5 — Recommendations

* Genre-based recommendations.
* Rating-based recommendations.
* Simple explanation for recommended entries.

---

## License

This project is licensed under the MIT License.

See the `LICENSE` file for more details.
