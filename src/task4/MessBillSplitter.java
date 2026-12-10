package task4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MessBillSplitter {

    private final ArrayList<String> participants = new ArrayList<>();
    private final ArrayList<Expense> expenses = new ArrayList<>();
    private final HashMap<String, Double> balances = new HashMap<>();

    public void addParticipant(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Participant name cannot be blank.");
        }
        String trimmed = name.trim();
        if (findParticipantKey(trimmed) != null) {
            throw new IllegalArgumentException(trimmed + " is already in the group.");
        }
        participants.add(trimmed);
        balances.put(trimmed, 0.0);
    }

    public void logExpense(String paidBy, double amount, String description) {
        if (paidBy == null || paidBy.isBlank()) {
            throw new IllegalArgumentException("Payer name cannot be blank.");
        }
        String canonicalPayer = findParticipantKey(paidBy.trim());
        if (canonicalPayer == null) {
            canonicalPayer = paidBy.trim();
            addParticipant(canonicalPayer);
        }
        expenses.add(new Expense(canonicalPayer, amount, description));
        recalculateBalances();
    }

    public ArrayList<Expense> getExpenses() {
        return expenses;
    }

    public HashMap<String, Double> getBalances() {
        return balances;
    }

    private String findParticipantKey(String name) {
        for (String existing : participants) {
            if (existing.equalsIgnoreCase(name)) {
                return existing;
            }
        }
        return null;
    }

    private void recalculateBalances() {
        balances.clear();
        if (participants.isEmpty()) {
            return;
        }

        Map<String, Long> paidPaise = new HashMap<>();
        for (String person : participants) {
            paidPaise.put(person, 0L);
        }

        long totalPaise = 0;
        for (Expense expense : expenses) {
            long amountPaise = Math.round(expense.getAmount() * 100);
            totalPaise += amountPaise;
            paidPaise.put(expense.getPaidBy(), paidPaise.get(expense.getPaidBy()) + amountPaise);
        }

        int count = participants.size();
        long baseShare = totalPaise / count;
        long remainder = totalPaise % count;

        for (int i = 0; i < count; i++) {
            String person = participants.get(i);
            long share = baseShare + (i < remainder ? 1 : 0);
            long netPaise = paidPaise.get(person) - share;
            balances.put(person, netPaise / 100.0);
        }
    }

    public void printExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses logged yet.");
            return;
        }

        System.out.println("\n--- Logged Mess Expenses ---");
        System.out.printf("%-4s %-15s %-12s %-25s%n", "#", "Paid By", "Amount", "For");
        System.out.println("-----------------------------------------------------------");
        double total = 0;
        for (int i = 0; i < expenses.size(); i++) {
            Expense e = expenses.get(i);
            total += e.getAmount();
            System.out.printf("%-4d %-15s Rs. %-8.2f %-25s%n",
                    i + 1, e.getPaidBy(), e.getAmount(), e.getDescription());
        }
        System.out.println("-----------------------------------------------------------");
        System.out.printf("Total Spent: Rs. %.2f across %d roommate(s)%n", total, participants.size());
    }

    public void printSettlementSummary() {
        if (expenses.isEmpty() || participants.isEmpty()) {
            System.out.println("Log at least one expense before calculating settlements.");
            return;
        }

        recalculateBalances();

        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        double perPerson = total / participants.size();

        System.out.println("\n--- Balance Summary ---");
        System.out.printf("Total Expense : Rs. %.2f%n", total);
        System.out.printf("Equal Share   : Rs. %.2f per person%n", perPerson);
        System.out.println("--------------------------------------");

        for (String person : participants) {
            double bal = balances.getOrDefault(person, 0.0);
            if (bal > 0.005) {
                System.out.printf("%-15s : +Rs. %.2f (gets back)%n", person, bal);
            } else if (bal < -0.005) {
                System.out.printf("%-15s : -Rs. %.2f (owes)%n", person, -bal);
            } else {
                System.out.printf("%-15s :  Rs. 0.00 (settled)%n", person);
            }
        }

        List<String> debtors = new ArrayList<>();
        List<Long> debtAmounts = new ArrayList<>();
        List<String> creditors = new ArrayList<>();
        List<Long> creditAmounts = new ArrayList<>();

        for (String person : participants) {
            long netPaise = Math.round(balances.getOrDefault(person, 0.0) * 100);
            if (netPaise < 0) {
                debtors.add(person);
                debtAmounts.add(-netPaise);
            } else if (netPaise > 0) {
                creditors.add(person);
                creditAmounts.add(netPaise);
            }
        }

        System.out.println("\n--- Who Owes Whom ---");
        if (debtors.isEmpty()) {
            System.out.println("Everyone is already settled!");
            return;
        }

        int d = 0;
        int c = 0;
        while (d < debtors.size() && c < creditors.size()) {
            long owe = debtAmounts.get(d);
            long receive = creditAmounts.get(c);
            long transfer = Math.min(owe, receive);

            if (transfer > 0) {
                System.out.printf("%s owes %s Rs. %.2f%n",
                        debtors.get(d), creditors.get(c), transfer / 100.0);
            }

            debtAmounts.set(d, owe - transfer);
            creditAmounts.set(c, receive - transfer);

            if (debtAmounts.get(d) == 0) {
                d++;
            }
            if (creditAmounts.get(c) == 0) {
                c++;
            }
        }
    }

    public void loadSampleData() {
        participants.clear();
        expenses.clear();
        balances.clear();

        addParticipant("Aarav");
        addParticipant("Priya");
        addParticipant("Rohan");
        addParticipant("Sneha");

        logExpense("Aarav", 1200.00, "Weekly Vegetables & Groceries");
        logExpense("Priya", 600.00, "Milk & Bread");
        logExpense("Aarav", 400.00, "Gas Cylinder Refill");
        logExpense("Sneha", 200.00, "Spices & Tea");
    }

    public static void main(String[] args) {
        MessBillSplitter splitter = new MessBillSplitter();

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                printMenu();
                String choice = readLine(scanner);
                if (choice == null) {
                    System.out.println("\nInput ended. Exiting.");
                    break;
                }

                switch (choice.trim()) {
                    case "1" -> handleAddParticipant(scanner, splitter);
                    case "2" -> handleLogExpense(scanner, splitter);
                    case "3" -> splitter.printExpenses();
                    case "4" -> splitter.printSettlementSummary();
                    case "5" -> {
                        splitter.loadSampleData();
                        System.out.println("Sample hostel expenses loaded (4 roommates, 4 expenses).");
                        splitter.printExpenses();
                        splitter.printSettlementSummary();
                    }
                    case "6" -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid option. Please choose 1 to 6.");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Mess Bill Splitter ===");
        System.out.println("1. Add Roommate");
        System.out.println("2. Log Expense");
        System.out.println("3. View All Expenses");
        System.out.println("4. Calculate & Show Who Owes Whom");
        System.out.println("5. Load Sample Hostel Data");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    private static void handleAddParticipant(Scanner scanner, MessBillSplitter splitter) {
        System.out.print("Enter roommate name: ");
        String name = readLine(scanner);
        if (name == null) {
            return;
        }
        try {
            splitter.addParticipant(name);
            System.out.println("Added roommate: " + name.trim());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleLogExpense(Scanner scanner, MessBillSplitter splitter) {
        System.out.print("Who paid? ");
        String paidBy = readLine(scanner);
        if (paidBy == null) {
            return;
        }

        System.out.print("How much (Rs.)? ");
        String amountText = readLine(scanner);
        if (amountText == null) {
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountText.trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric amount.");
            return;
        }

        System.out.print("For what? ");
        String description = readLine(scanner);
        if (description == null) {
            return;
        }

        try {
            splitter.logExpense(paidBy, amount, description);
            System.out.println("Expense logged successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String readLine(Scanner scanner) {
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine();
    }
}
