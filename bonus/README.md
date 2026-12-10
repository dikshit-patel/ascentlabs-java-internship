# Bonus Task — Campus Event API (Spring Boot)

## Goal
Build a Spring Boot REST API for campus events with endpoints to create an event, list all events, and register for an event (testable via browser or Postman).

## Implementation
* **Project Root:** [`pom.xml`](pom.xml) (Spring Boot 4.2.0, Java 22, Maven Wrapper `mvnw.cmd`)
* **Key Files:**
  * [`CampusEventApiApplication.java`](src/main/java/in/ascentlabs/campusevent/CampusEventApiApplication.java) — Spring Boot entry point.
  * [`EventController.java`](src/main/java/in/ascentlabs/campusevent/controller/EventController.java) — REST endpoints under `/api/events`.
  * [`EventService.java`](src/main/java/in/ascentlabs/campusevent/service/EventService.java) — Thread-safe in-memory event store with sample seeded events, duplicate-email prevention, and capacity checks.
  * [`CampusEvent.java`](src/main/java/in/ascentlabs/campusevent/model/CampusEvent.java) & [`Registration.java`](src/main/java/in/ascentlabs/campusevent/model/Registration.java) — Domain models.
  * [`CreateEventRequest.java`](src/main/java/in/ascentlabs/campusevent/dto/CreateEventRequest.java), [`RegisterRequest.java`](src/main/java/in/ascentlabs/campusevent/dto/RegisterRequest.java), [`EventResponse.java`](src/main/java/in/ascentlabs/campusevent/dto/EventResponse.java) — Validated request/response DTOs.
  * [`ApiExceptionHandler.java`](src/main/java/in/ascentlabs/campusevent/exception/ApiExceptionHandler.java) — Global JSON error responses (`400`, `404`, `409`).

## API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/events` | List all campus events (open directly in a browser) |
| `GET` | `/api/events/{id}` | Get details for a single event |
| `POST` | `/api/events` | Create a new campus event |
| `POST` | `/api/events/{id}/register` | Register a student for an event |

### Sample Payloads (Postman / PowerShell)

**Create Event (`POST http://localhost:8080/api/events`)**
```json
{
  "title": "AI Study Jam",
  "venue": "Seminar Hall 2",
  "eventDate": "2026-12-20",
  "capacity": 40
}
```

**Register for Event (`POST http://localhost:8080/api/events/1/register`)**
```json
{
  "studentName": "Dikshit Patel",
  "studentEmail": "dikshit@college.edu"
}
```

## How to Run
* **IntelliJ IDEA:** Right-click [`bonus/pom.xml`](pom.xml) → **Add as Maven Project**, then run [`CampusEventApiApplication.java`](src/main/java/in/ascentlabs/campusevent/CampusEventApiApplication.java).
* **Command Line (Windows PowerShell):**
  ```powershell
  cd bonus
  $env:JAVA_HOME = "C:\Program Files\Java\jdk-22"
  .\mvnw.cmd spring-boot:run
  ```
* **Run Tests:**
  ```powershell
  .\mvnw.cmd test
  ```

## Reflection
* **What I built:** A Spring Boot REST API (`in.ascentlabs.campusevent`) supporting event creation, event listing, single-event lookup, and student registration with validation and clean HTTP status codes (`201`, `200`, `400`, `404`, `409`).
* **What broke:** Running Maven initially failed on a machine without a global `mvn` installation, and concurrent or duplicate registrations needed proper synchronization so capacity limits wouldn't be exceeded. Including the Maven Wrapper (`mvnw.cmd`) and synchronizing per-event registration checks resolved both.
* **What I'd do differently:** Persist events and registrations in a relational database using Spring Data JPA and add event cancellation / unregistration endpoints.
