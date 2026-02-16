# Hospital Management System

## Overview
The Hospital Management System (HMS) manages patients, doctors, appointments, prescriptions, and medications.  
It builds on a relational database from earlier labs and evolves into a **Spring Boot 3.x backend** using **Spring JDBC**, exposing both **RESTful** and **GraphQL APIs**. The project demonstrates layered architecture, validation, exception handling, AOP, and API documentation.

---

## Tech Stack
- Java 21
- Spring Boot 3.x
- PostgreSQL
- Spring JDBC (`JdbcTemplate`)
- REST & GraphQL APIs
- Jakarta Bean Validation
- Springdoc OpenAPI (Swagger UI)
- Maven

---

## 🧱 Architecture
```
Controller → Service → Repository → Database
```
- DTOs for input/output separation
- AOP for logging & monitoring
- Swagger for REST API documentation

---

## 🌍 Profiles
- `dev` – local development
- `test` – testing
- `prod` – production

Each profile uses its own `application-*.properties`.

---

## 🔌 API Features
- REST: CRUD, search, sort, validation, error handling
- GraphQL: queries & mutations with flexible data fetching
- Swagger UI: auto-generated documentation

---

## 🔁 Cross-Cutting Concerns (AOP)
Aspect-Oriented Programming (AOP) is used for logging and performance monitoring.
- `@Before` → method entry
- `@After` → method exit
- `@Around` → execution time

---

## Performance Comparison
| Operation         | REST | GraphQL |  
|-------------------|------|---------|  
| Get all patients  | 18ms | 21ms    |  
| Get patient by ID | 6ms  | 7ms     |  
| Create patient    | 12ms | 14ms    |  

**Observation:** REST is slightly faster for simple operations, while GraphQL offers more flexibility.

---

## 👤 Author
**Bruce Mutsinzi**

---