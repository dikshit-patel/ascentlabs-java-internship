# Task 4 — Mess Bill Splitter

## Goal
Log shared expenses (who paid, how much, and for what) using Java Collections (`ArrayList` for expenses and `HashMap` for balances) and display who owes whom.

## Implementation
* **Files:**
  * [`Expense.java`](Expense.java) — Model representing an expense (`paidBy`, `amount`, `description`) with input validation.
  * [`MessBillSplitter.java`](MessBillSplitter.java) — Stores participants and expenses in `ArrayList`s, tracks each person's net balance in a `HashMap<String, Double>`, computes exact equal-split settlements, and provides an interactive CLI menu (including a sample hostel dataset option).

## How to Run
* **IntelliJ IDEA:** Open [`MessBillSplitter.java`](MessBillSplitter.java) and click **Run**.
* **Command Line:**
  ```powershell
  javac -d out src/task4/*.java
  java -cp out task4.MessBillSplitter
  ```

## Sample Output
```text
--- Logged Mess Expenses ---
#    Paid By         Amount       For
-----------------------------------------------------------
1    Aarav           Rs. 1200.00  Weekly Vegetables & Groceries
2    Priya           Rs. 600.00   Milk & Bread
3    Aarav           Rs. 400.00   Gas Cylinder Refill
4    Sneha           Rs. 200.00   Spices & Tea
-----------------------------------------------------------
Total Spent: Rs. 2400.00 across 4 roommate(s)

--- Balance Summary ---
Total Expense : Rs. 2400.00
Equal Share   : Rs. 600.00 per person
--------------------------------------
Aarav           : +Rs. 1000.00 (gets back)
Priya           :  Rs. 0.00 (settled)
Rohan           : -Rs. 600.00 (owes)
Sneha           : -Rs. 400.00 (owes)

--- Who Owes Whom ---
Rohan owes Aarav Rs. 600.00
Sneha owes Aarav Rs. 400.00
```

## Reflection
* **What I built:** A console-based Mess Bill Splitter (`task4`) using `ArrayList<Expense>` to record shared expenses, `HashMap<String, Double>` to maintain net balances, and a greedy debtor-to-creditor matching loop to print minimal settlement transfers.
* **What broke:** Initially, splitting totals like Rs. 100.00 across 3 roommates using `double` left rounding differences of 1 paisa, and roommates who paid Rs. 0 were missed if only payers were tracked. Computing shares in integer paise with remainder distribution and maintaining an explicit participant list fixed both issues.
* **What I'd do differently:** Support uneven or selective expense splits (e.g., an item shared by only 2 out of 4 roommates) and save/load expense logs from a file.
