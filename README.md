# Student Management REST API

A production-ready REST API built with **Spring Boot**, **MySQL**, and **JPA/Hibernate** for managing student records.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Database | MySQL 8 |
| ORM | Spring Data JPA / Hibernate |
| Validation | Jakarta Bean Validation |
| Build Tool | Maven |

---

## Project Structure

```
src/
└── main/
    └── java/com/shilpi/studentapi/
        ├── controller/     # REST endpoints
        ├── service/        # Business logic
        ├── repository/     # Database queries
        ├── model/          # Entity classes
        └── exception/      # Error handling
```

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| POST | `/api/students` | Create new student |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |
| GET | `/api/students/course/{course}` | Filter by course |
| GET | `/api/students/search?name=xyz` | Search by name |
| GET | `/api/students/toppers?minGpa=8.0` | Get top students |

---

## Sample Requests

### Create a student
```http
POST /api/students
Content-Type: application/json

{
  "firstName": "Priya",
  "lastName": "Sharma",
  "email": "priya.sharma@example.com",
  "course": "MCA",
  "year": 2,
  "gpa": 8.5
}
```

### Response
```json
{
  "id": 1,
  "firstName": "Priya",
  "lastName": "Sharma",
  "email": "priya.sharma@example.com",
  "course": "MCA",
  "year": 2,
  "gpa": 8.5
}
```

### Validation error response
```json
{
  "timestamp": "2025-05-10T14:30:00",
  "status": 400,
  "error": "Validation Failed",
  "fieldErrors": {
    "email": "Please provide a valid email address",
    "firstName": "First name is required"
  }
}
```

---

## How to Run

### Prerequisites
- Java 17+
- MySQL 8+
- Maven 3.8+

### Steps

1. Clone the repository
```bash
git clone https://github.com/shilpisprasad/student-management-api.git
cd student-management-api
```

2. Create the database
```sql
CREATE DATABASE student_db;
```

3. Update `src/main/resources/application.properties`
```properties
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

4. Run the application
```bash
mvn spring-boot:run
```

5. Test with Postman or curl
```bash
curl http://localhost:8080/api/students
```

---

## Features

- Full CRUD operations
- Input validation with proper error messages
- Global exception handling
- Custom JPA queries (search by name, filter by GPA)
- Duplicate email detection
- Clean layered architecture (Controller → Service → Repository)

---

## Author

**Shilpi Prasad** — Java Backend Developer  
[LinkedIn](https://linkedin.com/in/shilpiprasad-565844204) · [GitHub](https://github.com/shilpisprasad)
