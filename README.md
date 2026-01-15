# Digital Library API

A Spring Boot REST API for managing a digital library with role-based access control and HTTP Basic authentication.

## Features

- **REST API** for book management (CRUD operations)
- **Role-Based Access Control** with ADMIN and USER roles
- **HTTP Basic Authentication** with custom JSON error responses
- **Spring Security** integration with UserDetailsService
- **Actuator endpoints** restricted to ADMIN role
- **JPA Repository** for database persistence

## Tech Stack

- **Framework**: Spring Boot
- **Security**: Spring Security
- **Database**: JPA/Hibernate
- **Java Version**: Java 25
- **Build Tool**: Maven

## Getting Started

### Prerequisites

- Java 25+
- Maven 3.6+
- Database (H2, MySQL, PostgreSQL, etc.)

### Installation

1. Clone the repository
2. Navigate to the project directory
3. Run the application:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Books (`/api/v1/books`)

| Method | Endpoint | Access | Description |
|--------|----------|--------|-------------|
| GET | `/api/v1/books` | Public | Retrieve all books |
| GET | `/api/v1/books/{id}` | Public | Get book by ID |
| POST | `/api/v1/books` | ADMIN | Create new book |
| PUT | `/api/v1/books/{id}` | ADMIN | Update entire book |
| PATCH | `/api/v1/books/{id}` | ADMIN | Partially update book |
| DELETE | `/api/v1/books/{id}` | ADMIN | Delete book |

### Actuator (`/actuator`)

| Endpoint | Access |
|----------|--------|
| `/actuator/**` | ADMIN |

## Authentication

Use HTTP Basic Authentication with your credentials:

```
Authorization: Basic base64(username:password)
```

### Example Request

```bash
curl -X GET http://localhost:8080/api/v1/books \
  -H "Authorization: Basic dXNlcm5hbWU6cGFzc3dvcmQ="
```

### Error Response

When authentication fails, the API returns a JSON error message:

```json
{
  "message": "User not found"
}
```

## Project Structure

```
src/
├── main/
│   ├── java/com/library/digital/
│   │   ├── config/           # Security & application configuration
│   │   ├── controller/       # REST endpoints
│   │   ├── exception/        # Custom exception handlers
│   │   ├── model/            # Entity classes (Book, User)
│   │   ├── repository/       # Data access layer
│   │   ├── service/          # Business logic
│   │   └── DigitalApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/library/digital/
        └── DigitalApplicationTests.java
```

## Configuration

Edit `application.properties` to configure:

- Server port
- Database connection
- JPA/Hibernate settings
- Logging levels

### Example Configuration

```properties
server.port=8080
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
logging.level.com.library.digital=DEBUG
```

## Database Schema

### Book Table

| Column | Type | Description |
|--------|------|-------------|
| id | Long | Primary key |
| title | String | Book title |
| author | String | Book author |
| publication_date | LocalDate | Publication date |
| is_available | Boolean | Availability status |

### User Table

| Column | Type | Description |
|--------|------|-------------|
| id | Long | Primary key |
| username | String | Unique username |
| password | String | Encrypted password |
| role | String | User role (ADMIN/USER) |

## Usage Examples

### Get All Books

```bash
curl -X GET http://localhost:8080/api/v1/books
```

### Create a Book (Admin Only)

```bash
curl -X POST http://localhost:8080/api/v1/books \
  -H "Authorization: Basic dXNlcm5hbWU6cGFzc3dvcmQ=" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Effective Java",
    "author": "Joshua Bloch",
    "publicationDate": "2008-05-28",
    "available": true
  }'
```

### Update a Book (Admin Only)

```bash
curl -X PUT http://localhost:8080/api/v1/books/1 \
  -H "Authorization: Basic dXNlcm5hbWU6cGFzc3dvcmQ=" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Effective Java (3rd Edition)",
    "author": "Joshua Bloch",
    "publicationDate": "2018-01-06",
    "available": true
  }'
```

### Delete a Book (Admin Only)

```bash
curl -X DELETE http://localhost:8080/api/v1/books/1 \
  -H "Authorization: Basic dXNlcm5hbWU6cGFzc3dvcmQ="
```

## Security Notes

- Passwords are encrypted using Spring Security's password encoder
- HTTP Basic Authentication is enabled for API access
- CSRF protection is disabled for API development (can be re-enabled for production)
- Unsafe HTTP methods (POST, PUT, DELETE, PATCH) require ADMIN role
- Safe HTTP methods (GET, HEAD, OPTIONS) require authentication

## Support
- For support please write an email to chief@rubinluitel.com.np

