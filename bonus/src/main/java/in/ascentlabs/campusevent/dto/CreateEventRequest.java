package in.ascentlabs.campusevent.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record CreateEventRequest(
        @NotBlank(message = "Event title is required")
        String title,

        @NotBlank(message = "Event venue is required")
        String venue,

        @NotNull(message = "Event date is required (YYYY-MM-DD)")
        LocalDate eventDate,

        @NotNull(message = "Capacity is required")
        @Min(value = 1, message = "Capacity must be at least 1")
        Integer capacity
) {
}
