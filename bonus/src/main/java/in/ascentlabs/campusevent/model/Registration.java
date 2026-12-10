package in.ascentlabs.campusevent.model;

import java.time.Instant;

public record Registration(
        String studentName,
        String studentEmail,
        Instant registeredAt
) {
}
