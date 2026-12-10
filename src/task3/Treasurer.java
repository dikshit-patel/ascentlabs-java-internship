package task3;

import java.util.List;

public class Treasurer extends Member {

    private double clubBalance;

    public Treasurer(String memberId, String name, String department, int year, double initialBalance) {
        super(memberId, name, department, year);
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.clubBalance = initialBalance;
    }

    public double getClubBalance() {
        return clubBalance;
    }

    public void addFunds(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        clubBalance += amount;
    }

    public boolean recordExpense(String description, double amount) {
        if (description == null || description.isBlank() || amount <= 0) {
            throw new IllegalArgumentException("Invalid expense details.");
        }
        if (amount > clubBalance) {
            return false;
        }
        clubBalance -= amount;
        return true;
    }

    @Override
    public boolean canManageFunds() {
        return true;
    }

    @Override
    public String getRole() {
        return "Treasurer";
    }

    @Override
    public String getResponsibilities() {
        return "Manage club funds, approve reimbursements, and maintain financial records.";
    }

    @Override
    public List<String> getPermissions() {
        return List.of("MANAGE_FUNDS", "APPROVE_EXPENSES", "VIEW_BUDGET", "GENERATE_REPORTS");
    }

    @Override
    public String performDuty() {
        return String.format("%s audited the club budget (remaining balance: Rs. %.2f).",
                getName(), clubBalance);
    }
}
