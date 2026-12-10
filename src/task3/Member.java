package task3;

import java.util.List;

public abstract class Member {

    private final String memberId;
    private String name;
    private String department;
    private int year;

    protected Member(String memberId, String name, String department, int year) {
        if (memberId == null || memberId.isBlank()) {
            throw new IllegalArgumentException("Member ID cannot be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department cannot be blank.");
        }
        if (year < 1 || year > 5) {
            throw new IllegalArgumentException("Year must be between 1 and 5.");
        }
        this.memberId = memberId.trim();
        this.name = name.trim();
        this.department = department.trim();
        this.year = year;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        this.name = name.trim();
    }

    public String getDepartment() {
        return department;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1 || year > 5) {
            throw new IllegalArgumentException("Year must be between 1 and 5.");
        }
        this.year = year;
    }

    public boolean canApproveEvents() {
        return false;
    }

    public boolean canManageFunds() {
        return false;
    }

    public abstract String getRole();

    public abstract String getResponsibilities();

    public abstract List<String> getPermissions();

    public abstract String performDuty();
}
