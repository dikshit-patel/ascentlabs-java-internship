package in.ascentlabs.campusevent.service;

import in.ascentlabs.campusevent.dto.CreateEventRequest;
import in.ascentlabs.campusevent.dto.EventResponse;
import in.ascentlabs.campusevent.dto.RegisterRequest;
import in.ascentlabs.campusevent.exception.EventNotFoundException;
import in.ascentlabs.campusevent.exception.EventRegistrationException;
import in.ascentlabs.campusevent.model.CampusEvent;
import in.ascentlabs.campusevent.model.Registration;
import jakarta.annotation.PostConstruct;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class EventService {

    private final Map<Long, CampusEvent> events = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @PostConstruct
    void seedSampleEvents() {
        createEvent(new CreateEventRequest(
                "Spring Boot Backend Bootcamp",
                "Auditorium Block A",
                LocalDate.now().plusDays(7),
                50
        ));
        createEvent(new CreateEventRequest(
                "Campus Hackathon Kickoff",
                "Innovation Lab",
                LocalDate.now().plusDays(14),
                100
        ));
    }

    public EventResponse createEvent(CreateEventRequest request) {
        long id = idGenerator.getAndIncrement();
        CampusEvent event = new CampusEvent(
                id,
                request.title().trim(),
                request.venue().trim(),
                request.eventDate(),
                request.capacity()
        );
        events.put(id, event);
        return EventResponse.from(event);
    }

    public List<EventResponse> listEvents() {
        return events.values().stream()
                .sorted(Comparator.comparingLong(CampusEvent::getId))
                .map(EventResponse::from)
                .toList();
    }

    public EventResponse getEventById(long eventId) {
        return EventResponse.from(findEvent(eventId));
    }

    public EventResponse registerForEvent(long eventId, RegisterRequest request) {
        CampusEvent event = findEvent(eventId);
        String name = request.studentName().trim();
        String email = request.studentEmail().trim().toLowerCase();

        synchronized (event) {
            if (event.hasRegistration(email)) {
                throw new EventRegistrationException(
                        "Student with email '" + email + "' is already registered for this event.");
            }
            if (event.isFull()) {
                throw new EventRegistrationException("Event '" + event.getTitle() + "' has reached full capacity.");
            }
            event.addRegistration(new Registration(name, email, Instant.now()));
        }

        return EventResponse.from(event);
    }

    private CampusEvent findEvent(long eventId) {
        CampusEvent event = events.get(eventId);
        if (event == null) {
            throw new EventNotFoundException(eventId);
        }
        return event;
    }
}
