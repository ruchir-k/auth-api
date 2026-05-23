# Java Spring Boot Auth API

A professional, production-ready RESTful Authentication API built with Spring Boot, implementing stateless JWT-based authentication and MySQL persistence.

## 🚀 Features

*   **Stateless Authentication**: Fully implemented JWT (JSON Web Token) authentication.
*   **Security**: Spring Security with custom filters for JWT validation.
*   **API Versioning**: Scalable route structure starting with `/api/v1`.
*   **DTO Pattern**: Secure data transfer separating internal entities from public API responses.
*   **Database**: JPA/Hibernate integration with MySQL.
*   **Code Standards**: Automated formatting with Spotless and Google Java Format.

## 🛠 Tech Stack

*   **Framework**: Spring Boot 3+
*   **Language**: Java 17/21
*   **Security**: Spring Security & JJWT
*   **Persistence**: Spring Data JPA & MySQL
*   **Boilerplate**: Lombok
*   **Formatting**: Spotless

## 🏗 Project Architecture

The project follows a clean, layered architecture:
*   `configs/`: Security, JWT filters, and bean configurations.
*   `controllers/`: REST endpoints (versioned under `/api/v1`).
*   `services/`: Business logic and authentication flow.
*   `repositories/`: Data access layer using JpaRepository.
*   `entities/`: JPA database models.
*   `dtos/`: Data Transfer Objects for secure request/response handling.

## 🚦 Getting Started

### Prerequisites
*   Java 17 or 21 installed.
*   MySQL instance running (accessible at `localhost:3307`).
*   Database `taskdb` created.

### Installation
1.  Clone the repository.
2.  Update `src/main/resources/application.properties` with your database credentials.
3.  Build the project:
    ```bash
    ./mvnw clean package
    ```

### Running the App
```bash
./mvnw spring-boot:run
```
The server will start on `http://localhost:8005`.

## 📡 API Endpoints

### Public Endpoints (Authentication)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/v1/auth/signup` | Register a new user |
| `POST` | `/api/v1/auth/login` | Authenticate and receive a JWT |

### Protected Endpoints (Requires `Authorization: Bearer <token>`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/v1/users/me` | Get currently authenticated user profile |
| `GET` | `/api/v1/users/` | List all registered users |

## 🛠 Development

### Code Formatting
This project uses **Spotless**. To ensure your code meets the standards, run:
```bash
./mvnw spotless:apply
```

### Key Practices
*   **Lombok**: Use `@Getter`, `@Setter`, and `@Accessors(chain = true)`.
*   **Transactions**: Service methods performing writes should be marked with `@Transactional`.
*   **DTOs**: Never return an `@Entity` directly; always map to a `UserDto`.
