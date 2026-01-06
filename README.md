# Task Manager API

A complete Spring Boot 2.7.x REST API for managing tasks with JWT authentication, built with Java 1.8.

## Features

- ✅ JWT-based authentication (HS256)
- ✅ UUID entity IDs
- ✅ RESTful API for task management (CRUD operations)
- ✅ Role-based access control (ADMIN/USER roles)
- ✅ H2 in-memory database
- ✅ Spring Security configuration
- ✅ Exception handling with custom error responses
- ✅ Pre-seeded admin user for immediate testing
- ✅ Docker support
- ✅ GitHub Actions CI/CD pipeline
- ✅ VS Code development settings

## Tech Stack

- **Java**: 1.8
- **Spring Boot**: 2.7.18
- **Spring Security**: JWT authentication
- **Spring Data JPA**: Data persistence
- **H2 Database**: In-memory database
- **Maven**: Build tool
- **JJWT**: JWT token library (0.9.1)

## Prerequisites

- JDK 1.8 or higher
- Maven 3.6+
- (Optional) Docker for containerization

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/JoseanMeonez/task-manager-api.git
cd task-manager-api
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`.

### 4. Access H2 Console (Optional)

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:taskdb`
- Username: `sa`
- Password: (leave empty)

## Default Credentials

The application seeds an admin user on startup:

- **Username**: `admin`
- **Password**: `password`

## API Endpoints

### Authentication

#### Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "password"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "username": "admin"
}
```

### Tasks

All task endpoints require authentication. Include the JWT token in the Authorization header:
```
Authorization: Bearer <your-jwt-token>
```

#### Create Task
```http
POST /api/tasks
Content-Type: application/json
Authorization: Bearer <token>

{
  "title": "Complete project documentation",
  "description": "Write comprehensive README and API docs",
  "status": "TODO",
  "priority": "HIGH"
}
```

#### Get All Tasks
```http
GET /api/tasks
Authorization: Bearer <token>
```

#### Get Task by ID
```http
GET /api/tasks/{id}
Authorization: Bearer <token>
```

#### Update Task
```http
PUT /api/tasks/{id}
Content-Type: application/json
Authorization: Bearer <token>

{
  "title": "Updated title",
  "description": "Updated description",
  "status": "IN_PROGRESS",
  "priority": "MEDIUM"
}
```

#### Delete Task
```http
DELETE /api/tasks/{id}
Authorization: Bearer <token>
```

## Data Models

### Task Status
- `TODO`
- `IN_PROGRESS`
- `DONE`

### Task Priority
- `LOW`
- `MEDIUM`
- `HIGH`

### User Roles
- `ROLE_USER`
- `ROLE_ADMIN`

## Testing

### Run Tests
```bash
mvn test
```

### Integration Test
The project includes an integration test that verifies:
- Application context loads successfully
- Actuator health endpoint is accessible

## Docker

### Build Docker Image
```bash
docker build -t task-manager-api .
```

### Run Docker Container
```bash
docker run -p 8080:8080 task-manager-api
```

## Development with VS Code

The project includes VS Code configuration files for enhanced development experience:

1. **Extensions**: Recommended extensions for Java and Spring Boot development
2. **Launch Configurations**: Debug configurations for running and attaching to the application
3. **Tasks**: Pre-configured Maven tasks (compile, test, package, run)

### VS Code Setup

1. Open the project in VS Code
2. Install recommended extensions when prompted
3. Use the Spring Boot Dashboard to run the application
4. Use the Debug panel to launch or attach to the application

## Project Structure

```
task-manager-api/
├── .github/
│   └── workflows/
│       └── ci.yml                    # GitHub Actions CI pipeline
├── .vscode/                          # VS Code settings
├── src/
│   ├── main/
│   │   ├── java/com/example/taskmanager/
│   │   │   ├── config/              # Security configuration
│   │   │   ├── controller/          # REST controllers
│   │   │   ├── domain/              # Entity classes
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── exception/           # Exception handling
│   │   │   ├── repository/          # JPA repositories
│   │   │   ├── security/            # JWT utilities
│   │   │   ├── service/             # Business logic
│   │   │   ├── startup/             # Data seeder
│   │   │   ├── util/                # Utility classes
│   │   │   └── TaskManagerApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/                         # Integration tests
├── Dockerfile
├── pom.xml
└── README.md
```

## Configuration

Key configuration properties in `application.properties`:

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:h2:mem:taskdb

# JWT (IMPORTANT: Set APP_JWT_SECRET environment variable in production!)
app.jwt.secret=${APP_JWT_SECRET:mySecretKeyForJWTTokenGenerationAndValidation12345678}
app.jwt.expiration-ms=86400000  # 24 hours

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

### Production Deployment

**⚠️ IMPORTANT**: Before deploying to production:

1. **Set a strong JWT secret**: 
   ```bash
   export APP_JWT_SECRET="your-strong-random-secret-key-here"
   ```
   Generate a secure secret using: `openssl rand -base64 64`

2. **Disable H2 Console**: Set `spring.h2.console.enabled=false`

3. **Use a production database** (PostgreSQL, MySQL, etc.) instead of H2

4. **Review security settings** in `SecurityConfig.java` for your use case

## Security

- Passwords are hashed using BCrypt
- JWT tokens expire after 24 hours (configurable)
- JWT secret key can be configured via environment variable `APP_JWT_SECRET` (recommended for production)
- Input validation on all API endpoints using Bean Validation (JSR-380)
- Endpoints under `/api/auth/**`, `/actuator/**`, and `/h2-console/**` are publicly accessible
- All other `/api/**` endpoints require authentication

## CI/CD

The project includes a GitHub Actions workflow that:
- Builds the project on push/PR to main/develop branches
- Runs all tests
- Uses JDK 8 (Temurin distribution)
- Caches Maven dependencies for faster builds

## License

This project is a starter template and is provided as-is for educational and development purposes.

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## Support

For issues and questions, please open an issue on GitHub.

---

**Happy Coding!** 🚀
