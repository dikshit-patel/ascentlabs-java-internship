package in.ascentlabs.campusevent.dto;

import in.ascentlabs.campusevent.model.CampusEvent;
import in.ascentlabs.campusevent.model.Registration;
import java.time.LocalDate;
import java.util.List;

public record EventResponse(
        long id,
        String title,
        String venue,
        LocalDate eventDate,
        int capacity,
        int registeredCount,
        int availableSeats,
        List<Registration> registrations
) {
    public static EventResponse from(CampusEvent event) {
        List<Registration> regs = event.getRegistrations();
        int registeredCount = regs.size();
        int availableSeats = Math.max(0, event.getCapacity() - registeredCount);
        return new EventResponse(
                event.getId(),
                event.getTitle(),
                event.getVenue(),
                event.getEventDate(),
                event.getCapacity(),
                registeredCount,
                availableSeats,
                regs
        );
    }
}
