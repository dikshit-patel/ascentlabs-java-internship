# Ascent Labs — Java Programming Internship

Solutions, code walkthroughs, and task reflections for the **Ascent Labs Java Programming Internship** (Java 22).

## Repository Structure

| Task | Topic | Folder | UML Diagrams | Status |
| :--- | :--- | :--- | :--- | :--- |
| Task 1 | Number Guessing Game (*First Lines of Code*) | [src/task1](src/task1) | — | Completed |
| Task 2 | Text Toolkit | [src/task2](src/task2) | — | Completed |
| Task 3 | Campus Club Manager (OOP) | [src/task3](src/task3) | [Class & Sequence](src/task3/README.md#uml-diagrams) | Completed |
| Task 4 | Mess Bill Splitter (Collections) | [src/task4](src/task4) | — | Completed |
| Task 5 | Report Card Generator (File I/O & Exceptions) | [src/task5](src/task5) | — | Completed |
| Task 6 | Core Task 6 | [src/task6](src/task6) | — | Pending |
| Bonus | Campus Event API (Spring Boot) | [bonus](bonus) | [Class & Sequence](bonus/README.md#uml-diagrams) | Completed |

## How to Run

* **IntelliJ IDEA:** Open the project folder, navigate to `src/taskX/`, and run the `main` method from the editor. For the Spring Boot Bonus Task, right-click [`bonus/pom.xml`](bonus/pom.xml) → **Add as Maven Project** and run `CampusEventApiApplication`.
* **Command Line (JDK 22):**
  ```powershell
  javac -d out src/task1/*.java
  java -cp out task1.NumberGuessingGame
  ```
* **Spring Boot API (`bonus/`):**
  ```powershell
  cd bonus
  .\mvnw.cmd spring-boot:run
  ```
