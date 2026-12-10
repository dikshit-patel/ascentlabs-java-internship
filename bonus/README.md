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

## UML Diagrams

### Class Diagram

```mermaid
classDiagram
    class CampusEventApiApplication {
        +main(String[] args) void
    }

    class EventController {
        -EventService eventService
        +EventController(EventService eventService)
        +createEvent(CreateEventRequest request) ResponseEntity~EventResponse~
        +listEvents() List~EventResponse~
        +getEvent(long id) EventResponse
        +registerForEvent(long id, RegisterRequest request) EventResponse
    }

    class EventService {
        -Map~Long, CampusEvent~ events
        -AtomicLong idGenerator
        ~seedSampleEvents() void
        +createEvent(CreateEventRequest request) EventResponse
        +listEvents() List~EventResponse~
        +getEventById(long eventId) EventResponse
        +registerForEvent(long eventId, RegisterRequest request) EventResponse
        -findEvent(long eventId) CampusEvent
    }

    class CampusEvent {
        -long id
        -String title
        -String venue
        -LocalDate eventDate
        -int capacity
        -List~Registration~ registrations
        +getId() long
        +getTitle() String
        +getVenue() String
        +getEventDate() LocalDate
        +getCapacity() int
        +getRegistrations() List~Registration~
        +getRegisteredCount() int
        +isFull() boolean
        +hasRegistration(String email) boolean
        +addRegistration(Registration registration) void
    }

    class Registration {
        <<record>>
        +String studentName
        +String studentEmail
        +Instant registeredAt
    }

    class CreateEventRequest {
        <<record>>
        +String title
        +String venue
        +LocalDate eventDate
        +Integer capacity
    }

    class RegisterRequest {
        <<record>>
        +String studentName
        +String studentEmail
    }

    class EventResponse {
        <<record>>
        +long id
        +String title
        +String venue
        +LocalDate eventDate
        +int capacity
        +int registeredCount
        +int availableSeats
        +List~Registration~ registrations
        +from(CampusEvent event)$ EventResponse
    }

    class ApiExceptionHandler {
        +handleNotFound(EventNotFoundException ex) ResponseEntity~Map~
        +handleConflict(EventRegistrationException ex) ResponseEntity~Map~
        +handleValidation(MethodArgumentNotValidException ex) ResponseEntity~Map~
        +handleUnreadable(HttpMessageNotReadableException ex) ResponseEntity~Map~
    }

    class EventNotFoundException
    class EventRegistrationException

    CampusEventApiApplication ..> EventController : boots
    EventController --> EventService : delegates to
    EventController ..> CreateEventRequest : receives
    EventController ..> RegisterRequest : receives
    EventController ..> EventResponse : returns
    EventService "1" o-- "*" CampusEvent : manages
    EventService ..> EventResponse : maps via from()
    EventService ..> EventNotFoundException : throws
    EventService ..> EventRegistrationException : throws
    CampusEvent "1" *-- "*" Registration : contains
    EventResponse ..> Registration : includes
    ApiExceptionHandler ..> EventNotFoundException : handles (404)
    ApiExceptionHandler ..> EventRegistrationException : handles (409)
```

### Sequence Diagram

```mermaid
sequenceDiagram
    actor Client as Client (Browser / Postman)
    participant Controller as EventController
    participant Service as EventService
    participant Event as CampusEvent
    participant Handler as ApiExceptionHandler

    Note over Client,Handler: 1. Create Campus Event
    Client->>Controller: POST /api/events (CreateEventRequest)
    alt Validation fails
        Controller-->>Handler: MethodArgumentNotValidException
        Handler-->>Client: 400 Bad Request (JSON error)
    else Valid payload
        Controller->>Service: createEvent(request)
        Service->>Event: new CampusEvent(id, title, venue, date, capacity)
        Service-->>Controller: EventResponse.from(event)
        Controller-->>Client: 201 Created (EventResponse JSON)
    end

    Note over Client,Handler: 2. List All Events
    Client->>Controller: GET /api/events
    Controller->>Service: listEvents()
    Service-->>Controller: List of EventResponse (sorted by id)
    Controller-->>Client: 200 OK (JSON array)

    Note over Client,Handler: 3. Register for an Event
    Client->>Controller: POST /api/events/{id}/register (RegisterRequest)
    Controller->>Service: registerForEvent(id, request)
    Service->>Service: findEvent(id)
    alt Event not found
        Service-->>Handler: EventNotFoundException
        Handler-->>Client: 404 Not Found (JSON error)
    else Event exists
        Service->>Event: hasRegistration(email) & isFull()
        alt Duplicate email or capacity full
            Service-->>Handler: EventRegistrationException
            Handler-->>Client: 409 Conflict (JSON error)
        else Seat available
            Service->>Event: addRegistration(Registration)
            Service-->>Controller: EventResponse.from(event)
            Controller-->>Client: 200 OK (updated EventResponse JSON)
        end
    end
```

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
