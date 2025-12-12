# Luce Duce – Backend

Spring Boot backend for the **Luce Duce** project.  
Provides REST APIs for courses, students, and enrollments.

The project currently uses an **in-memory H2 database** for local development and learning purposes.

---

## Tech stack
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 (in-memory database)

---

## Project structure
src/
├─ main/
│ ├─ java/...
│ └─ resources/
│ ├─ application.properties
│ └─ data.sql
└─ test/...


---

## Running the project locally

### Requirements
- Java 17+ (or project-specified version)
- Maven (or Maven Wrapper)

### Start the backend
```bash
./mvnw spring-boot:run

---
### The application start on
http://localhost:8080
