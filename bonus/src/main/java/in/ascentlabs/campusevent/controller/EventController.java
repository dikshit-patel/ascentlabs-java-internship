package in.ascentlabs.campusevent.controller;

import in.ascentlabs.campusevent.dto.CreateEventRequest;
import in.ascentlabs.campusevent.dto.EventResponse;
import in.ascentlabs.campusevent.dto.RegisterRequest;
import in.ascentlabs.campusevent.service.EventService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<EventResponse> createEvent(@Valid @RequestBody CreateEventRequest request) {
        EventResponse created = eventService.createEvent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<EventResponse> listEvents() {
        return eventService.listEvents();
    }

    @GetMapping("/{id}")
    public EventResponse getEvent(@PathVariable long id) {
        return eventService.getEventById(id);
    }

    @PostMapping("/{id}/register")
    public EventResponse registerForEvent(
            @PathVariable long id,
            @Valid @RequestBody RegisterRequest request) {
        return eventService.registerForEvent(id, request);
    }
}
