# Clash-Aware Planner - Java Full Stack Application

## Overview
This is a Java-based full-stack web application for managing class schedules and detecting conflicts. It demonstrates various Java concepts and modern Spring Boot framework usage.

## Java Concepts Demonstrated

### 1. **Object-Oriented Programming (OOP)**
- **Classes and Objects**: `ClassSchedule`, `Conflict`, `ClassScheduleController`
- **Encapsulation**: Private fields with public getters/setters
- **Inheritance**: Repository interfaces extending `JpaRepository`
- **Polymorphism**: Method overloading and overriding

### 2. **Annotations**
- **@Entity**: JPA entity mapping
- **@Table**: Database table mapping
- **@Id**: Primary key identification
- **@GeneratedValue**: Auto-increment strategy
- **@Autowired**: Dependency injection
- **@RestController**: REST API controller
- **@RequestMapping**: URL mapping
- **@GetMapping, @PostMapping, @PutMapping, @DeleteMapping**: HTTP method mapping

### 3. **Spring Framework Concepts**
- **Dependency Injection**: Using `@Autowired` annotation
- **Inversion of Control (IoC)**: Spring container manages object lifecycle
- **Aspect-Oriented Programming (AOP)**: Transaction management with `@Transactional`
- **Spring Boot Auto-configuration**: Automatic configuration based on dependencies

### 4. **JPA (Java Persistence API)**
- **Entity Mapping**: Mapping Java objects to database tables
- **Repository Pattern**: Data access layer abstraction
- **Query Methods**: Automatic query generation from method names
- **Custom Queries**: Using `@Query` annotation for complex queries

### 5. **Exception Handling**
- **Try-Catch Blocks**: Exception handling in service layer
- **Custom Exceptions**: `IllegalArgumentException` for validation
- **ResponseEntity**: HTTP response handling with proper status codes

### 6. **Java 8+ Features**
- **LocalTime**: Modern time API usage
- **Optional**: Null safety for database queries
- **Stream API**: Collection processing (implicit in repository methods)

### 7. **Collections Framework**
- **List**: For storing collections of objects
- **ArrayList**: Dynamic array implementation
- **Generics**: Type-safe collections with `<ClassSchedule>`, `<Long>`

### 8. **Validation**
- **Bean Validation**: Using `@NotBlank`, `@NotNull` annotations
- **Custom Validation**: Business logic validation in service layer

### 9. **REST API Design**
- **RESTful Endpoints**: Following REST conventions
- **HTTP Methods**: GET, POST, PUT, DELETE operations
- **JSON Serialization**: Automatic object-to-JSON conversion
- **CORS Configuration**: Cross-origin resource sharing

### 10. **Transaction Management**
- **@Transactional**: Declarative transaction management
- **ACID Properties**: Ensuring data consistency

## Project Structure

```
java-backend/
├── src/main/java/com/example/clashawareplanner/
│   ├── ClashAwarePlannerApplication.java    # Main Spring Boot application
│   ├── controller/
│   │   └── ClassScheduleController.java     # REST API controller
│   ├── model/
│   │   ├── ClassSchedule.java              # JPA entity
│   │   └── Conflict.java                   # JPA entity
│   ├── repository/
│   │   └── ClassScheduleRepository.java    # Data access layer
│   └── service/
│       └── ClassScheduleService.java       # Business logic layer
├── src/main/resources/
│   └── application.properties              # Configuration
└── pom.xml                                 # Maven dependencies
```

## How to Run

1. **Prerequisites**:
   - Java 17 or higher
   - Maven 3.6 or higher

2. **Run the Application**:
   ```bash
   cd java-backend
   mvn spring-boot:run
   ```

3. **Access the Application**:
   - API Base URL: `http://localhost:8080/api`
   - H2 Console: `http://localhost:8080/h2-console`

## API Endpoints

- `GET /api/classes` - Get all class schedules
- `GET /api/classes/{id}` - Get class schedule by ID
- `POST /api/classes` - Create new class schedule
- `PUT /api/classes/{id}` - Update class schedule
- `DELETE /api/classes/{id}` - Delete class schedule
- `GET /api/classes/day/{day}` - Get classes by day
- `GET /api/classes/conflicts` - Get all conflicts
- `GET /api/classes/statistics` - Get statistics
- `POST /api/classes/check-conflicts` - Check for conflicts

## Java Learning Outcomes

This project demonstrates:
- Modern Java development practices
- Spring Boot framework usage
- REST API design and implementation
- Database integration with JPA
- Exception handling and validation
- Dependency injection and IoC
- Transaction management
- Maven project structure
- Configuration management

## Frontend Integration

The Java backend can be integrated with any frontend framework (React, Angular, Vue.js) or static HTML/JavaScript. The REST API provides JSON responses that can be consumed by frontend applications.

