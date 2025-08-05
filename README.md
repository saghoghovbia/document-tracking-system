# Document Tracking System (DTS)

This is a backend REST API built with Java Spring Boot for tracking document containers and their associated activities.

## 📦 Features

- CRUD for:
  - Activity Type
  - Container Type
  - Document Container
  - Document Container Activity
- RESTful API endpoints
- DTO/Entity separation
- Role-based security (to be added)
- Full unit/integration test coverage (Jacoco, JUnit, Mockito)
- Postman collection included for testing

## 🚀 Getting Started

### Prerequisites

- Java 17+
- Gradle
- Oracle DB or H2 (for testing)

### Run the App

```bash
./gradlew bootRun
```

### Test

```bash
./gradlew test
```

## 🧪 Postman

Import the collection in `/postman/DTS_All_Endpoints.postman_collection.json`  
Set `{{base_url}}` to `http://localhost:8080`

## 🔐 Security

🔒 Spring Security will be enabled with `@RolesAllowed` once endpoint testing is complete.

## 🗂️ Project Structure

```
src/
 └── main/
      └── java/com/skillz/dts/
          ├── controllers/
          ├── handlers/
          ├── dtos/
          ├── mappers/
          ├── repositories/
          └── entities/
```
