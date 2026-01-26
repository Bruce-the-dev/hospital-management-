---

# Hospital Management System

## Overview
The **Hospital Management System (HMS)** manages hospital operations such as patients, doctors, appointments, prescriptions, and medications.  
It builds on a relational database from earlier labs and evolves into a **Spring Boot 3.x backend** using **Spring JDBC**, exposing both **RESTful** and **GraphQL APIs**. The project demonstrates layered architecture, validation, exception handling, AOP, environment-based configuration, and API documentation.

---

##  Tech Stack
- **Language:** Java 21  
- **Framework:** Spring Boot 3.x  
- **Database:** PostgreSQL  
- **Persistence:** Spring JDBC (`JdbcTemplate`)  
- **APIs:** REST & GraphQL  
- **Validation:** Jakarta Bean Validation  
- **Docs:** Springdoc OpenAPI (Swagger UI)  
- **Build Tool:** Maven  

---

## Architecture
Layered design ensures separation of concerns:

```
Controller → Service → Repository → Database
```
- **DTOs** separate input validation from API responses.  
- **AOP** handles logging and performance monitoring centrally.  

---

## Profiles
Supports multiple environments via Spring Profiles:
- `dev` – local development  
- `test` – testing  
- `prod` – production  

Each profile uses its own `application-*.properties`.

---

##  API Features
- **REST:** CRUD, search, sort, validation, error handling.  
- **GraphQL:** Queries & mutations with flexible data fetching.  
- **Swagger UI:** Auto-generated documentation for easy testing.  

---

## Author
**Bruce Mutsinzi**

---

