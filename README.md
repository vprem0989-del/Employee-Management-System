
# Employee Management System

A backend REST API application built using Spring Boot to manage employees and departments with secure JWT-based authentication.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Spring Security
- JWT (JSON Web Token)
- Maven
- JUnit & Mockito
- Postman
- Git & GitHub

## Features

### Authentication & Security
- User Registration
- User Login
- JWT-based Authentication
- Password Encryption
- Secured REST APIs

### Employee Management
- Create Employee
- Get All Employees
- Get Employee By ID
- Update Employee
- Delete Employee
- Search Employee By Name
- Find Employee By Email
- Filter Employees By Department and Status
- Update Employee Status
- Pagination and Sorting

### Department Management
- Create Department
- Get All Departments
- Update Department
- Delete Department

### Additional Features
- Input Validation
- Global Exception Handling
- Duplicate Resource Handling
- Logging
- Caching
- Unit Testing

## Project Structure

```text
src/main/java/com/ems/employee_management_system
│
├── controller
├── dto
├── entity
├── exception
├── repository
├── security
└── service
```

## Database Configuration

1. Create a MySQL database:

```sql
CREATE DATABASE employee_management_system;
```

2. Configure the following environment variables:

```text
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
JWT_SECRET=your_secure_jwt_secret
```

3. The application uses these environment variables in `application.properties`.

## Run the Application

Clone the repository:

```bash
git clone https://github.com/vprem0989-del/Employee-Management-System.git
```

Open the project in IntelliJ IDEA.

Configure the required environment variables and run:

```text
EmployeeManagementSystemApplication.java
```


The application runs on port `9192`.

**Note:** This is a REST API backend application, not a frontend website. Use Postman to access and test the APIs. Protected endpoints require JWT authentication.


```text
Base URL: http://localhost:9192
```

## API Endpoints

| Module | Method | Endpoint |
|---|---|---|
| Auth | POST | `/api/auth/register` |
| Auth | POST | `/api/auth/login` |
| Employee | GET | `/api/employees` |
| Employee | POST | `/api/employees` |
| Employee | GET | `/api/employees/{id}` |
| Employee | PUT | `/api/employees/{id}` |
| Employee | DELETE | `/api/employees/{id}` |
| Department | GET | `/api/departments` |
| Department | POST | `/api/departments` |
| Department | PUT | `/api/departments/{id}` |
| Department | DELETE | `/api/departments/{id}` |

## Testing

REST APIs were tested using Postman.

Unit tests were written using JUnit and Mockito.

---

**Developed as a Java Backend Development Project.**
