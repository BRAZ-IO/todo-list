# Todo-List API

A robust REST API for task management built with **Spring Boot 3** and **PostgreSQL**. This project provides a complete backend solution for creating, managing, and tracking todos with enterprise-grade features.

## 🚀 Features

- **RESTful API** with full CRUD operations
- **PostgreSQL** database integration
- **Pagination** for large datasets
- **Input validation** and error handling
- **Comprehensive testing** with JUnit and Mockito
- **Enterprise architecture** with layered design
- **Automatic database migrations** with Hibernate

## 📋 API Endpoints

| Method | Endpoint | Description |
| ------ | ----------- | ------------ |
| `GET` | `/api/todos` | List all todos (paginated) |
| `GET` | `/api/todos/{id}` | Get todo by ID |
| `POST` | `/api/todos` | Create new todo |
| `PUT` | `/api/todos/{id}` | Update todo |
| `DELETE` | `/api/todos/{id}` | Delete todo |
| `GET` | `/api/todos/status/{completed}` | Filter by completion status |
| `GET` | `/api/todos/search` | Search todos by title |
| `PATCH` | `/api/todos/{id}/complete` | Mark todo as completed |
| `PATCH` | `/api/todos/{id}/pending` | Mark todo as pending |
| `GET` | `/api/todos/stats/pending` | Count pending todos |
| `GET` | `/api/todos/stats/completed` | Count completed todos |

## 🛠️ Technology Stack

- **Java 17** - Modern Java with latest features
- **Spring Boot 3.2.5** - Enterprise framework
- **Spring Data JPA** - Database abstraction
- **PostgreSQL** - Production-grade database
- **Maven** - Dependency management
- **JUnit 5** - Unit testing
- **Mockito** - Mock testing framework

## 📦 Installation

### Prerequisites

- **Java 17** or higher
- **PostgreSQL** running on localhost:5432
- **Maven** 3.6+

### Database Setup

1. **Install PostgreSQL** and ensure it's running
2. **Create database** (optional - uses default `postgres` db):
   ```sql
   CREATE DATABASE todolist;
   ```
3. **Update credentials** in `application.properties` if needed

### Quick Start

```bash
# Clone the repository
git clone https://github.com/BRAZ-IO/todo-list.git
cd todo-list/backend

# Run the application
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## 📚 API Usage

### Create a Todo

```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Buy groceries",
    "description": "Milk, eggs, bread"
  }'
```

### Get All Todos (Paginated)

```bash
curl "http://localhost:8080/api/todos?page=0&size=10&sort=createdAt,desc"
```

### Mark Todo as Completed

```bash
curl -X PATCH http://localhost:8080/api/todos/1/complete
```

## 🧪 Testing

Run the test suite:

```bash
# Run all tests
mvn test

# Run tests with coverage
mvn clean test jacoco:report
```

## 🏗️ Project Structure

```
backend/
├── src/main/java/com/example/todolist/
│   ├── controller/     # REST API endpoints
│   ├── service/        # Business logic
│   ├── repository/     # Data access layer
│   ├── entity/         # JPA entities
│   ├── dto/           # Data transfer objects
│   ├── exception/     # Custom exceptions
│   └── utility/       # Helper classes
└── src/main/resources/
    └── application.properties  # Configuration
```

## 🔧 Configuration

Key configuration properties in `application.properties`:

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=root

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## 🚀 Future Enhancements

- [ ] **Swagger/OpenAPI** documentation
- [ ] **JWT Authentication** and authorization
- [ ] **Docker** containerization
- [ ] **CI/CD pipeline** with GitHub Actions
- [ ] **Redis** caching layer
- [ ] **Audit logging** and monitoring
- [ ] **GraphQL** endpoint
- [ ] **WebSocket** for real-time updates

## 🤝 Contributing

We welcome contributions! Please follow our guidelines:

1. **Fork** the repository
2. **Create** a feature branch (`git checkout -b feature/amazing-feature`)
3. **Commit** your changes (`git commit -m 'Add amazing feature'`)
4. **Push** to the branch (`git push origin feature/amazing-feature`)
5. **Open** a Pull Request

### Code Style

- Follow **Java conventions**
- Write **unit tests** for new features
- Update **documentation** as needed
- Use **conventional commits**

## 📄 License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- **Spring Boot** team for the excellent framework
- **PostgreSQL** community for the robust database
- All **contributors** who help improve this project

---



