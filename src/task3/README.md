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

## UML Diagrams

### Class Diagram

```mermaid
classDiagram
    class Member {
        <<abstract>>
        -String memberId
        -String name
        -String department
        -int year
        #Member(String memberId, String name, String department, int year)
        +getMemberId() String
        +getName() String
        +setName(String name) void
        +getDepartment() String
        +getYear() int
        +setYear(int year) void
        +canApproveEvents() boolean
        +canManageFunds() boolean
        +getRole()* String
        +getResponsibilities()* String
        +getPermissions()* List~String~
        +performDuty()* String
    }

    class President {
        -List~String~ approvedEvents
        +President(String memberId, String name, String department, int year)
        +approveEvent(String eventName) void
        +getApprovedEvents() List~String~
        +canApproveEvents() boolean
        +getRole() String
        +getResponsibilities() String
        +getPermissions() List~String~
        +performDuty() String
    }

    class Treasurer {
        -double clubBalance
        +Treasurer(String memberId, String name, String department, int year, double initialBalance)
        +getClubBalance() double
        +addFunds(double amount) void
        +recordExpense(String description, double amount) boolean
        +canManageFunds() boolean
        +getRole() String
        +getResponsibilities() String
        +getPermissions() List~String~
        +performDuty() String
    }

    class Volunteer {
        -String assignedTeam
        -int hoursLogged
        +Volunteer(String memberId, String name, String department, int year, String assignedTeam)
        +getAssignedTeam() String
        +getHoursLogged() int
        +logHours(int hours) void
        +getRole() String
        +getResponsibilities() String
        +getPermissions() List~String~
        +performDuty() String
    }

    class CampusClubManager {
        -String clubName
        -List~Member~ members
        +CampusClubManager(String clubName)
        +addMember(Member member) void
        +getMembers() List~Member~
        +printSummary() void
        -buildAccessLabel(Member member) String
        +main(String[] args)$ void
    }

    Member <|-- President : extends
    Member <|-- Treasurer : extends
    Member <|-- Volunteer : extends
    CampusClubManager "1" o-- "*" Member : manages
```

### Sequence Diagram

```mermaid
sequenceDiagram
    actor Runner as main()
    participant Club as CampusClubManager
    participant Pres as President
    participant Treas as Treasurer
    participant Vol as Volunteer

    Runner->>Club: new CampusClubManager("CodeCraft Tech Club")
    Runner->>Pres: new President("M-101", ...)
    Runner->>Treas: new Treasurer("M-102", ..., 15000.00)
    Runner->>Vol: new Volunteer("M-103", ..., "Logistics")

    Runner->>Pres: approveEvent("Java Bootcamp")
    Runner->>Treas: recordExpense("Workshop Banners", 2250.00)
    Treas-->>Runner: true (balance updated)
    Runner->>Vol: logHours(6)

    Runner->>Club: addMember(president)
    Club->>Club: check duplicate memberId
    Runner->>Club: addMember(treasurer)
    Runner->>Club: addMember(volunteer1)

    Runner->>Club: printSummary()
    loop For each Member in members (Polymorphism)
        Club->>Pres: canApproveEvents() / canManageFunds()
        Club->>Pres: getRole() / getResponsibilities() / getPermissions() / performDuty()
        Pres-->>Club: role details & approved events summary
        Club->>Treas: getRole() / getResponsibilities() / getPermissions() / performDuty()
        Treas-->>Club: role details & remaining balance summary
        Club->>Vol: getRole() / getResponsibilities() / getPermissions() / performDuty()
        Vol-->>Club: role details & logged hours summary
    end
    Club-->>Runner: Print formatted directory & role breakdown
```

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
