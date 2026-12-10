# Task 3 — Campus Club Manager

## Goal
Model a college club using a base `Member` class and role-specific subclasses (`President`, `Treasurer`, `Volunteer`) with distinct responsibilities/permissions, and print a clean summary of all members.

## Implementation
* **Files:**
  * [`Member.java`](Member.java) — Abstract base class with encapsulated fields (`memberId`, `name`, `department`, `year`), input validation, default access checks (`canApproveEvents`, `canManageFunds`), and abstract polymorphic methods (`getRole`, `getResponsibilities`, `getPermissions`, `performDuty`).
  * [`President.java`](President.java) — Tracks approved events, grants `canApproveEvents()`, and defines President permissions/duties.
  * [`Treasurer.java`](Treasurer.java) — Encapsulates `clubBalance` with `addFunds()` and `recordExpense()`, grants `canManageFunds()`, and defines Treasurer permissions/duties.
  * [`Volunteer.java`](Volunteer.java) — Tracks `assignedTeam` and `hoursLogged` via `logHours()`, with Volunteer permissions/duties.
  * [`CampusClubManager.java`](CampusClubManager.java) — Manages the club roster (`List<Member>`), prevents duplicate member IDs, and prints the summary table plus role breakdown using polymorphism.

## How to Run
* **IntelliJ IDEA:** Open [`CampusClubManager.java`](CampusClubManager.java) and click **Run**.
* **Command Line:**
  ```powershell
  javac -d out src/task3/*.java
  java -cp out task3.CampusClubManager
  ```

## Sample Output
```text
==========================================================================
  CodeCraft Tech Club - Member Directory (4 Members)
==========================================================================
ID       Name               Role         Department     Year   Special Access
--------------------------------------------------------------------------
M-101    Aarav Sharma       President    CSE            4      Events
M-102    Priya Nair         Treasurer    IT             3      Funds
M-103    Rohan Verma        Volunteer    ECE            2      Standard
M-104    Sneha Patel        Volunteer    CSE            1      Standard
```

## Reflection
* **What I built:** An object-oriented Campus Club Manager (`task3`) with an abstract `Member` base class, `President`, `Treasurer`, and `Volunteer` subclasses, encapsulated state with validation, and polymorphic summary reporting in `CampusClubManager`.
* **What broke:** Initially, keeping role permissions only as display strings made roles feel identical in code, and non-ASCII characters like em-dashes rendered as garbled symbols in the Windows terminal. Adding explicit boolean capability methods (`canApproveEvents`, `canManageFunds`), role-specific actions (`approveEvent`, `recordExpense`, `logHours`), and switching console output to ASCII fixed both.
* **What I'd do differently:** Add an interactive CLI menu to register new members and record expenses or volunteer hours dynamically at runtime, or persist the roster to a file.
