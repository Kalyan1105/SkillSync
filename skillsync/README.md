# SkillSync - Peer Learning & Mentor Matching Platform

A simplified microservices project built with Spring Boot 3.2 + Spring Cloud 2023.

---

## Services & Ports

| Service          | Port |
|------------------|------|
| Eureka Server    | 8761 |
| API Gateway      | 8080 |
| User Service     | 8081 |
| Session Service  | 8082 |
| Learning Service | 8083 |

---

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Spring Cloud 2023.0.0 (Eureka, Gateway, OpenFeign)
- H2 In-Memory Database (per service)
- Lombok

---

## Startup Order

Start services in this exact order:

```
1. eureka-server
2. api-gateway
3. user-service
4. session-service
5. learning-service
```

Run each with:
```bash
cd <service-folder>
mvn spring-boot:run
```

---

## Eureka Dashboard

Visit: http://localhost:8761

---

## H2 Consoles

| Service          | URL                                     |
|------------------|-----------------------------------------|
| User Service     | http://localhost:8081/h2-console        |
| Session Service  | http://localhost:8082/h2-console        |
| Learning Service | http://localhost:8083/h2-console        |

JDBC URL for each: `jdbc:h2:mem:<dbname>` (userdb / sessiondb / learningdb)

---

## API Reference (via Gateway on port 8080)

### Auth & Users
| Method | Endpoint               | Description          |
|--------|------------------------|----------------------|
| POST   | /auth/register         | Register a user      |
| POST   | /auth/login            | Login                |
| GET    | /users/{id}            | Get user by ID       |
| GET    | /users                 | Get all users        |
| GET    | /mentors               | Get all mentors      |
| PUT    | /mentors/{id}/approve  | Approve mentor       |

### Sessions
| Method | Endpoint                   | Description           |
|--------|----------------------------|-----------------------|
| POST   | /sessions                  | Book a session        |
| PUT    | /sessions/{id}/accept      | Accept session        |
| PUT    | /sessions/{id}/reject      | Reject session        |
| PUT    | /sessions/{id}/cancel      | Cancel session        |
| PUT    | /sessions/{id}/complete    | Complete session      |
| GET    | /sessions/user/{userId}    | Get sessions by user  |

### Skills
| Method | Endpoint   | Description     |
|--------|------------|-----------------|
| POST   | /skills    | Add a skill     |
| GET    | /skills    | Get all skills  |

### Groups
| Method | Endpoint            | Description       |
|--------|---------------------|-------------------|
| POST   | /groups             | Create group      |
| POST   | /groups/{id}/join   | Join group        |
| POST   | /groups/{id}/leave  | Leave group       |
| GET    | /groups             | Get all groups    |

### Reviews
| Method | Endpoint               | Description              |
|--------|------------------------|--------------------------|
| POST   | /reviews               | Add a review             |
| GET    | /reviews/mentor/{id}   | Get reviews for mentor   |

---

## Sample Requests

### Register a Mentor
```json
POST /auth/register
{
  "name": "Alice",
  "email": "alice@example.com",
  "password": "password123",
  "role": "ROLE_MENTOR",
  "skills": "Java,Spring Boot",
  "experience": 5
}
```

### Approve Mentor (Admin action)
```
PUT /mentors/1/approve
```

### Register a Learner
```json
POST /auth/register
{
  "name": "Bob",
  "email": "bob@example.com",
  "password": "password123",
  "role": "ROLE_LEARNER",
  "skills": "Python",
  "experience": 1
}
```

### Book a Session
```json
POST /sessions
{
  "mentorId": 1,
  "learnerId": 2,
  "sessionDate": "2025-06-15T10:00:00"
}
```

### Add a Review
```json
POST /reviews
{
  "mentorId": 1,
  "userId": 2,
  "rating": 5,
  "comment": "Great mentor!"
}
```

---

## Load Balancing (Optional Demo)

Run a second User Service instance on port 8084:
```bash
cd user-service
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8084"
```

Feign will automatically load-balance between 8081 and 8084.

---

## Architecture

```
Client
  |
API Gateway (8080)
  |
  +---> User Service    (8081) [Auth, Profiles, Mentors]
  +---> Session Service (8082) [Booking] --> Feign --> User Service
  +---> Learning Service(8083) [Skills, Groups, Reviews] --> Feign --> User Service

All services registered with Eureka (8761)
```
