package in.ascentlabs.campusevent.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CampusEvent {

    private final long id;
    private final String title;
    private final String venue;
    private final LocalDate eventDate;
    private final int capacity;
    private final List<Registration> registrations = new ArrayList<>();

    public CampusEvent(long id, String title, String venue, LocalDate eventDate, int capacity) {
        this.id = id;
        this.title = title;
        this.venue = venue;
        this.eventDate = eventDate;
        this.capacity = capacity;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getVenue() {
        return venue;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public int getCapacity() {
        return capacity;
    }

    public synchronized List<Registration> getRegistrations() {
        return Collections.unmodifiableList(new ArrayList<>(registrations));
    }

    public synchronized int getRegisteredCount() {
        return registrations.size();
    }

    public synchronized boolean isFull() {
        return registrations.size() >= capacity;
    }

    public synchronized boolean hasRegistration(String email) {
        for (Registration registration : registrations) {
            if (registration.studentEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }

    public synchronized void addRegistration(Registration registration) {
        registrations.add(registration);
    }
}
