# Task 1 — Number Guessing Game

## Goal
Pick a random number in a range (1–100), take user guesses in a loop, give too-high / too-low feedback, and print the total number of attempts once guessed correctly.

## Implementation
* **File:** [`NumberGuessingGame.java`](NumberGuessingGame.java)
* **Key Features:**
  * Generates a random integer between `1` and `100` using `java.util.Random`.
  * Validates user input (handles non-numeric entries and out-of-range numbers without crashing or counting them as attempts).
  * Tracks valid guesses and prints singular/plural attempt grammar on completion.

## How to Run
* **IntelliJ IDEA:** Open [`NumberGuessingGame.java`](NumberGuessingGame.java) and click **Run**.
* **Command Line:**
  ```powershell
  javac -d out src/task1/NumberGuessingGame.java
  java -cp out task1.NumberGuessingGame
  ```

## Sample Output
```text
=== Number Guessing Game ===
I have picked a number between 1 and 100.
Enter your guess: abc
'abc' is not a valid number. Please enter an integer between 1 and 100.
Enter your guess: 50
Too low! Try a higher number.
Enter your guess: 75
Too high! Try a lower number.
Enter your guess: 63
Correct! You guessed 63 in 3 attempts.
```

## Reflection
* **What I built:** A console-based Number Guessing Game (`task1.NumberGuessingGame`) that picks a random number from 1 to 100, gives too-high/too-low hints, validates input, and displays total attempts on completion.
* **What broke:** Entering non-numeric text (like letters) originally caused `Scanner.nextInt()` to throw an `InputMismatchException`, and out-of-range guesses like `0` or `150` were still counted as attempts. Adding `hasNextInt()` and range checks inside `readValidGuess` resolved both issues.
* **What I'd do differently:** Add a play-again prompt with selectable difficulty ranges and track the fewest attempts across rounds.
