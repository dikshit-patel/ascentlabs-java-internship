# Task 5 — Report Card Generator

## Goal
Read student names and marks from a text file, calculate percentage and grade, handle missing files or invalid marks gracefully, and write the final report to a new output file.

## Implementation
* **Files:**
  * [`StudentResult.java`](StudentResult.java) — Model storing each student's name, valid marks list, total, max total, percentage, and grade.
  * [`ReportCardGenerator.java`](ReportCardGenerator.java) — Reads and validates CSV-style student records using `BufferedReader`, handles missing files / directory paths / `NumberFormatException` / out-of-range marks without crashing, computes grades and class stats, and writes the report using `BufferedWriter`.
  * [`students.txt`](students.txt) — Sample input dataset containing valid student rows as well as intentionally invalid rows (`abc`, `105`, malformed row) to demonstrate graceful error handling.
  * [`report_card.txt`](report_card.txt) — Generated report card output file.

## How to Run
* **IntelliJ IDEA:** Open [`ReportCardGenerator.java`](ReportCardGenerator.java), click **Run**, and press **Enter** twice to use the default input/output files (or enter custom file paths).
* **Command Line:**
  ```powershell
  javac -d out src/task5/*.java
  java -cp out task5.ReportCardGenerator
  ```
  You can also pass paths directly as arguments:
  ```powershell
  java -cp out task5.ReportCardGenerator src/task5/students.txt src/task5/report_card.txt
  ```

## Reflection
* **What I built:** A file-based Report Card Generator (`task5`) that reads student marks from a text file, calculates percentages and letter grades, skips bad records with clear line-by-line warnings, and writes a formatted report card to disk.
* **What broke:** Early on, a single bad entry like `abc` or an out-of-range mark (`105`) caused parsing to fail for the whole file, and `%-11.2f%%` in `String.format` inserted spaces between the number and the `%` sign. Wrapping per-line parsing in its own validation block and formatting the percentage as a string before column padding fixed both.
* **What I'd do differently:** Support subject names in the header row so the report card can display individual subject scores alongside the overall percentage and grade.
