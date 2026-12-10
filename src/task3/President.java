package task3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class President extends Member {

    private final List<String> approvedEvents = new ArrayList<>();

    public President(String memberId, String name, String department, int year) {
        super(memberId, name, department, year);
    }

    public void approveEvent(String eventName) {
        if (eventName == null || eventName.isBlank()) {
            throw new IllegalArgumentException("Event name cannot be blank.");
        }
        approvedEvents.add(eventName.trim());
    }

    public List<String> getApprovedEvents() {
        return Collections.unmodifiableList(approvedEvents);
    }

    @Override
    public boolean canApproveEvents() {
        return true;
    }

    @Override
    public String getRole() {
        return "President";
    }

    @Override
    public String getResponsibilities() {
        return "Lead club meetings, approve campus events, and oversee all teams.";
    }

    @Override
    public List<String> getPermissions() {
        return List.of("APPROVE_EVENTS", "MANAGE_MEMBERS", "VIEW_BUDGET", "REPRESENT_CLUB");
    }

    @Override
    public String performDuty() {
        if (approvedEvents.isEmpty()) {
            return getName() + " chaired the weekly executive meeting.";
        }
        return getName() + " approved events: " + String.join(", ", approvedEvents) + ".";
    }
}
