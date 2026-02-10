### How to Run (Local Setup)

Prerequisites

* Java 25
* Gradle 9.3.0
* IDE (IntelliJ / Eclipse / VS Code)

Steps

* git clone <repository-url>
* cd starterTemplateService
* ./gradlew clean
* ./gradlew build

Verify :
GET:
http://localhost:8080/health
Expected Response:
{ "status": "UP" }

POST /example :
http://localhost:8080/example
RequestBody
{
"userId": "123",
"value": 42
}

ResponseBody
{
"status": "SUCCESS",
"requestId": "uuid"
}

### Architecture Layers

* Controller → Handles HTTP requests
* Service → Business logic
* Repository → Data access abstraction
* Entity → Database models
* DTO → Request / Response objects
* Filter → Cross-cutting concerns
* Exception → Centralized error handling

### Core Features

* Health Monitoring uses Spring Boot Actuator.
Endpoint:
GET /actuator/health

#### Request Correlation
* Each request has unique X-Request-Id
* Stored in MDC
* Automatically attached to logs

#### Benefits:
* Traceability
* Faster debugging
* Distributed tracing ready

#### Logging:
Logs contain:
* Timestamp
* Request ID
* Log level
* Class name
* Message

#### Error Handling:
* Centralized using @RestControllerAdvice.

Standard error format:

"status": "ERROR",
"code": "INTERNAL_ERROR",
"message": "Unexpected error occurred",
"requestId": "abc-123"

### Database Strategy

* Spring Data JPA
* Hibernate auto-DDL disabled
* Supports in-house DB or external DB
* Migration tools recommended

* Configuration Strategy

Profile-based configuration:
* local
* dev
* prodgit 
Each environment has its own settings.

### Benefits

* Consistent service design
* Reduced boilerplate
* Faster project startup
* Easier onboarding
* Production safe

### Assumptions & Trade-offs

* Used in-memory / simple database configuration for quick setup.
* Basic validation only.
* No authentication/authorization added yet.
* Logging kept minimal.
* No caching layer implemented initially.
These choices reduce complexity and speed up development.

### Future Enhancements

* Add Authentication & Authorization (JWT / OAuth2)
* Add Centralized Exception Handling
* Add Swagger/OpenAPI Documentation
* Add Caching (Redis)
* Add Pagination & Filtering
* Add Unit & Integration Tests
* Add CI/CD Pipeline
* Add Docker Support
* Add Monitoring (Prometheus, Grafana)
* Add Actuator Health Checks

