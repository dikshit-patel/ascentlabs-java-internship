package in.ascentlabs.campusevent.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
        @NotBlank(message = "Student name is required")
        String studentName,

        @NotBlank(message = "Student email is required")
        @Email(message = "Student email must be a valid email address")
        String studentEmail
) {
}
