package task3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CampusClubManager {

    private final String clubName;
    private final List<Member> members = new ArrayList<>();

    public CampusClubManager(String clubName) {
        if (clubName == null || clubName.isBlank()) {
            throw new IllegalArgumentException("Club name cannot be blank.");
        }
        this.clubName = clubName.trim();
    }

    public void addMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }
        for (Member existing : members) {
            if (existing.getMemberId().equalsIgnoreCase(member.getMemberId())) {
                throw new IllegalArgumentException("Duplicate member ID: " + member.getMemberId());
            }
        }
        members.add(member);
    }

    public List<Member> getMembers() {
        return Collections.unmodifiableList(members);
    }

    public void printSummary() {
        System.out.println("==========================================================================");
        System.out.printf("  %s - Member Directory (%d Members)%n", clubName, members.size());
        System.out.println("==========================================================================");
        System.out.printf("%-8s %-18s %-12s %-14s %-6s %-15s%n",
                "ID", "Name", "Role", "Department", "Year", "Special Access");
        System.out.println("--------------------------------------------------------------------------");

        for (Member member : members) {
            String access = buildAccessLabel(member);
            System.out.printf("%-8s %-18s %-12s %-14s %-6d %-15s%n",
                    member.getMemberId(),
                    member.getName(),
                    member.getRole(),
                    member.getDepartment(),
                    member.getYear(),
                    access);
        }

        System.out.println("\n--- Role Responsibilities, Permissions & Actions ---");
        for (Member member : members) {
            System.out.printf("%s (%s - %s)%n",
                    member.getName(), member.getRole(), member.getMemberId());
            System.out.println("  Responsibilities : " + member.getResponsibilities());
            System.out.println("  Permissions      : " + String.join(", ", member.getPermissions()));
            System.out.println("  Recent Action    : " + member.performDuty());
        }
    }

    private String buildAccessLabel(Member member) {
        List<String> flags = new ArrayList<>();
        if (member.canApproveEvents()) {
            flags.add("Events");
        }
        if (member.canManageFunds()) {
            flags.add("Funds");
        }
        return flags.isEmpty() ? "Standard" : String.join("+", flags);
    }

    public static void main(String[] args) {
        CampusClubManager club = new CampusClubManager("CodeCraft Tech Club");

        President president = new President("M-101", "Aarav Sharma", "CSE", 4);
        Treasurer treasurer = new Treasurer("M-102", "Priya Nair", "IT", 3, 15000.00);
        Volunteer volunteer1 = new Volunteer("M-103", "Rohan Verma", "ECE", 2, "Logistics");
        Volunteer volunteer2 = new Volunteer("M-104", "Sneha Patel", "CSE", 1, "Design & Media");

        president.approveEvent("Java Bootcamp");
        president.approveEvent("Annual Hackathon");
        treasurer.recordExpense("Workshop Banners", 2250.00);
        volunteer1.logHours(6);
        volunteer2.logHours(4);

        club.addMember(president);
        club.addMember(treasurer);
        club.addMember(volunteer1);
        club.addMember(volunteer2);

        club.printSummary();
    }
}
