# Task Management API - Project Structure

## Directory Structure

```
task-management-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── yourname/
│   │   │           └── taskmanagement/
│   │   │               ├── TaskManagementApplication.java
│   │   │               │
│   │   │               ├── config/
│   │   │               │   ├── SecurityConfig.java
│   │   │               │   ├── OpenApiConfig.java
│   │   │               │   └── CorsConfig.java
│   │   │               │
│   │   │               ├── controller/
│   │   │               │   ├── AuthController.java
│   │   │               │   ├── TaskController.java
│   │   │               │   └── CategoryController.java
│   │   │               │
│   │   │               ├── dto/
│   │   │               │   ├── request/
│   │   │               │   │   ├── LoginRequest.java
│   │   │               │   │   ├── RegisterRequest.java
│   │   │               │   │   ├── TaskCreateRequest.java
│   │   │               │   │   └── TaskUpdateRequest.java
│   │   │               │   │
│   │   │               │   └── response/
│   │   │               │       ├── AuthResponse.java
│   │   │               │       ├── TaskResponse.java
│   │   │               │       ├── ErrorResponse.java
│   │   │               │       └── PageResponse.java
│   │   │               │
│   │   │               ├── entity/
│   │   │               │   ├── User.java
│   │   │               │   ├── Task.java
│   │   │               │   ├── Category.java
│   │   │               │   └── BaseEntity.java
│   │   │               │
│   │   │               ├── repository/
│   │   │               │   ├── UserRepository.java
│   │   │               │   ├── TaskRepository.java
│   │   │               │   └── CategoryRepository.java
│   │   │               │
│   │   │               ├── service/
│   │   │               │   ├── AuthService.java
│   │   │               │   ├── TaskService.java
│   │   │               │   ├── CategoryService.java
│   │   │               │   └── impl/
│   │   │               │       ├── AuthServiceImpl.java
│   │   │               │       ├── TaskServiceImpl.java
│   │   │               │       └── CategoryServiceImpl.java
│   │   │               │
│   │   │               ├── security/
│   │   │               │   ├── JwtTokenProvider.java
│   │   │               │   ├── JwtAuthenticationFilter.java
│   │   │               │   ├── CustomUserDetailsService.java
│   │   │               │   └── JwtAuthenticationEntryPoint.java
│   │   │               │
│   │   │               ├── exception/
│   │   │               │   ├── GlobalExceptionHandler.java
│   │   │               │   ├── ResourceNotFoundException.java
│   │   │               │   ├── DuplicateResourceException.java
│   │   │               │   └── UnauthorizedException.java
│   │   │               │
│   │   │               └── util/
│   │   │                   ├── AppConstants.java
│   │   │                   └── ValidationUtils.java
│   │   │
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── application-dev.yml
│   │       ├── application-prod.yml
│   │       └── db/
│   │           └── migration/
│   │               ├── V1__create_users_table.sql
│   │               ├── V2__create_categories_table.sql
│   │               └── V3__create_tasks_table.sql
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── yourname/
│                   └── taskmanagement/
│                       ├── controller/
│                       │   ├── AuthControllerTest.java
│                       │   └── TaskControllerTest.java
│                       │
│                       ├── service/
│                       │   ├── AuthServiceTest.java
│                       │   └── TaskServiceTest.java
│                       │
│                       └── repository/
│                           ├── UserRepositoryTest.java
│                           └── TaskRepositoryTest.java
│
├── .gitignore
├── docker-compose.yml
├── Dockerfile
├── pom.xml
└── README.md
```

## Key Files Explanation

### Main Application Class
- **TaskManagementApplication.java**: Entry point with `@SpringBootApplication`

### Configuration Layer
- **SecurityConfig.java**: JWT security, password encoding, HTTP security
- **OpenApiConfig.java**: Swagger/SpringDoc configuration
- **CorsConfig.java**: CORS settings for frontend integration

### Controller Layer (REST endpoints)
- **AuthController.java**: `/api/auth/register`, `/api/auth/login`
- **TaskController.java**: `/api/tasks` - CRUD operations
- **CategoryController.java**: `/api/categories` - manage task categories

### DTO Layer (Data Transfer Objects)
- Separate request and response DTOs
- Never expose entities directly to API consumers
- Use validation annotations (@NotNull, @Email, @Size)

### Entity Layer (Database models)
- **BaseEntity.java**: Common fields (id, createdAt, updatedAt)
- **User.java**: User entity with authentication fields
- **Task.java**: Task entity with relationships
- **Category.java**: Category entity

### Repository Layer
- Extends JpaRepository
- Custom query methods using Spring Data JPA

### Service Layer
- Business logic
- Interface + Implementation pattern for better testability

### Security Layer
- **JwtTokenProvider**: Generate and validate JWT tokens
- **JwtAuthenticationFilter**: Intercept requests and validate tokens
- **CustomUserDetailsService**: Load user details for authentication

### Exception Handling
- **GlobalExceptionHandler**: Centralized exception handling with @ControllerAdvice
- Custom exceptions for different error scenarios

### Database Migrations
- Flyway migrations in `db/migration/`
- Versioned SQL files for schema changes

## Essential Dependencies (pom.xml)

```xml
<dependencies>
    <!-- Spring Boot Starters -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-security</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>
    
    <!-- Database -->
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
    </dependency>
    
    <!-- Flyway for migrations -->
    <dependency>
        <groupId>org.flywaydb</groupId>
        <artifactId>flyway-core</artifactId>
    </dependency>
    
    <!-- JWT -->
    <dependency>
        <groupId>io.jsonwebtoken</groupId>
        <artifactId>jjwt-api</artifactId>
        <version>0.11.5</version>
    </dependency>
    <dependency>
        <groupId>io.jsonwebtoken</groupId>
        <artifactId>jjwt-impl</artifactId>
        <version>0.11.5</version>
    </dependency>
    <dependency>
        <groupId>io.jsonwebtoken</groupId>
        <artifactId>jjwt-jackson</artifactId>
        <version>0.11.5</version>
    </dependency>
    
    <!-- Lombok -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
    
    <!-- OpenAPI/Swagger -->
    <dependency>
        <groupId>org.springdoc</groupId>
        <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
        <version>2.2.0</version>
    </dependency>
    
    <!-- Testing -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-test</artifactId>
        <scope>test</scope>
    </dependency>
    <dependency>
        <groupId>org.springframework.security</groupId>
        <artifactId>spring-security-test</artifactId>
        <scope>test</scope>
    </dependency>
</dependencies>
```

## Development Order

1. **Setup & Configuration** (Day 1)
   - Create Spring Boot project using Spring Initializr
   - Setup PostgreSQL with Docker
   - Configure application.yml
   - Create base entity and utility classes

2. **Authentication** (Day 2-3)
   - User entity and repository
   - JWT security configuration
   - Auth service and controller
   - Test registration and login

3. **Core Features** (Day 4-6)
   - Category entity, repository, service, controller
   - Task entity with relationships
   - Task CRUD operations
   - Search and filtering

4. **Testing & Documentation** (Day 7-8)
   - Write unit and integration tests
   - Configure Swagger documentation
   - Create comprehensive README
   - Docker setup

5. **Refinement** (Day 9-10)
   - Exception handling improvements
   - Validation enhancements
   - Performance optimization
   - Code cleanup

## Quick Start Commands

```bash
# Create project structure
mkdir -p task-management-api
cd task-management-api

# Initialize with Spring Initializr or Maven
mvn archetype:generate -DgroupId=com.yourname -DartifactId=task-management-api

# Start PostgreSQL with Docker
docker-compose up -d

# Run application
mvn spring-boot:run

# Run tests
mvn test

# Build Docker image
docker build -t task-management-api .
```

## Environment Variables

Create `.env` file:
```
DATABASE_URL=jdbc:postgresql://localhost:5432/taskdb
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=postgres
JWT_SECRET=your-secret-key-min-256-bits
JWT_EXPIRATION=86400000
```

This structure follows Spring Boot best practices and makes your code maintainable and testable!