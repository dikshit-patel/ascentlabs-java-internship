package task4;

public class Expense {

    private final String paidBy;
    private final double amount;
    private final String description;

    public Expense(String paidBy, double amount, String description) {
        if (paidBy == null || paidBy.isBlank()) {
            throw new IllegalArgumentException("Payer name cannot be blank.");
        }
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be blank.");
        }
        this.paidBy = paidBy.trim();
        this.amount = amount;
        this.description = description.trim();
    }

    public String getPaidBy() {
        return paidBy;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }
}
