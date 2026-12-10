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
* **What I built:** A console-based Number Guessing Game in Java (`task1.NumberGuessingGame`) using `Random`, `Scanner`, loops, conditionals, and an input-validation helper method.
* **What broke:** _Add any issue you noticed while testing/reviewing (e.g., `Scanner.nextInt()` throwing `InputMismatchException` on text input before adding `hasNextInt()` validation)._
* **What I'd do differently:** _Add what you'd improve next (e.g., adding difficulty levels or a play-again loop)._
