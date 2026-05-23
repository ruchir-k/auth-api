# Auth API Project

This is a Spring Boot application that provides a RESTful Authentication API. It implements stateless authentication using JSON Web Tokens (JWT) and uses MySQL for data persistence.

## Project Overview

*   **Technology Stack**: Java 17+, Spring Boot, Spring Security, Spring Data JPA.
*   **Authentication**: JWT-based stateless authentication.
*   **Database**: MySQL (connected on `localhost:3307` via Docker by default).
*   **Libraries**:
    *   **Lombok**: Used to reduce boilerplate code (Getters, Setters, etc.).
    *   **JJWT (io.jsonwebtoken)**: For JWT creation and validation.
    *   **Spotless**: For consistent code formatting.

## Architecture

The project follows a standard Spring Boot layered architecture:
*   `com.ruchir.auth_api.entities`: Contains the JPA entities (e.g., `User`).
*   `com.ruchir.auth_api.repositories`: Data access layer interfaces (e.g., `UserRepository`).
*   `com.ruchir.auth_api.services`: Business logic layer (e.g., `AuthenticationService`, `JwtService`).
*   `com.ruchir.auth_api.controllers`: REST controllers handling HTTP requests (e.g., `AuthenticationController`).
*   `com.ruchir.auth_api.configs`: Security and application configurations.
*   `com.ruchir.auth_api.dtos`: Data Transfer Objects for requests.
*   `com.ruchir.auth_api.responses`: Response wrappers for API endpoints.

## Building and Running

### Prerequisites
*   Java 17 or 21.
*   MySQL instance running (expected at `jdbc:mysql://localhost:3307/taskdb`).

### Key Commands
*   **Build the project**: `./mvnw clean package`
*   **Compile only**: `./mvnw compile`
*   **Run the application**: `./mvnw spring-boot:run`
*   **Run tests**: `./mvnw test`
*   **Apply code formatting**: `./mvnw spotless:apply`
*   **Check code formatting**: `./mvnw spotless:check`

## Development Conventions

*   **Formatting**: The project uses **Spotless** with the **Google Java Format (AOSP style)**. Always run `./mvnw spotless:apply` before committing changes.
*   **Lombok**: Use Lombok annotations like `@Getter`, `@Setter`, and `@Accessors(chain = true)` to keep entities and DTOs clean.
*   **Security**:
    *   Passwords are encoded using `BCryptPasswordEncoder`.
    *   The API uses a stateless session policy; every request to protected endpoints must include a `Bearer <token>` header.
    *   Public endpoints are mapped under `/auth/**`.
*   **JPA**: Use `GenerationType.AUTO` or `GenerationType.IDENTITY` for ID generation. Note that `AUTO` may create a `hibernate_sequence` or similar table depending on the Hibernate version.
