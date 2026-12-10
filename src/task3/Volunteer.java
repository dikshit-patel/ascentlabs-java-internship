package task3;

import java.util.List;

public class Volunteer extends Member {

    private final String assignedTeam;
    private int hoursLogged;

    public Volunteer(String memberId, String name, String department, int year, String assignedTeam) {
        super(memberId, name, department, year);
        if (assignedTeam == null || assignedTeam.isBlank()) {
            throw new IllegalArgumentException("Assigned team cannot be blank.");
        }
        this.assignedTeam = assignedTeam.trim();
        this.hoursLogged = 0;
    }

    public String getAssignedTeam() {
        return assignedTeam;
    }

    public int getHoursLogged() {
        return hoursLogged;
    }

    public void logHours(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Logged hours must be positive.");
        }
        hoursLogged += hours;
    }

    @Override
    public String getRole() {
        return "Volunteer";
    }

    @Override
    public String getResponsibilities() {
        return "Support event logistics, registrations, and promotion under " + assignedTeam + ".";
    }

    @Override
    public List<String> getPermissions() {
        return List.of("ASSIST_EVENTS", "LOG_HOURS");
    }

    @Override
    public String performDuty() {
        return String.format("%s contributed %d hour(s) with the %s team.",
                getName(), hoursLogged, assignedTeam);
    }
}
