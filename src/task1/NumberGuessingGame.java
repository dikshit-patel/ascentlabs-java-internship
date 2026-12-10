package task1;

import java.util.Random;
import java.util.Scanner;

/**
 * Task 1: Number Guessing Game.
 * Picks a random number between 1 and 100 and guides the player with
 * "too high" or "too low" hints until they guess it correctly.
 */
public class NumberGuessingGame {

    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;

    public static void main(String[] args) {
        Random random = new Random();
        int targetNumber = random.nextInt(MIN_NUMBER, MAX_NUMBER + 1);
        int attempts = 0;

        System.out.println("=== Number Guessing Game ===");
        System.out.printf("I have picked a number between %d and %d.%n", MIN_NUMBER, MAX_NUMBER);

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                int guess = readValidGuess(scanner);
                if (guess == -1) {
                    System.out.println("\nInput ended. Exiting game.");
                    break;
                }
                attempts++;

                if (guess < targetNumber) {
                    System.out.println("Too low! Try a higher number.");
                } else if (guess > targetNumber) {
                    System.out.println("Too high! Try a lower number.");
                } else {
                    String attemptLabel = (attempts == 1) ? "attempt" : "attempts";
                    System.out.printf("Correct! You guessed %d in %d %s.%n",
                            targetNumber, attempts, attemptLabel);
                    break;
                }
            }
        }
    }

    /**
     * Prompts the user until a valid integer within [MIN_NUMBER, MAX_NUMBER] is entered.
     * Non-numeric or out-of-range entries are rejected without counting as an attempt.
     */
    private static int readValidGuess(Scanner scanner) {
        while (true) {
            System.out.print("Enter your guess: ");
            if (!scanner.hasNext()) {
                return -1;
            }
            if (!scanner.hasNextInt()) {
                String invalidInput = scanner.next();
                System.out.printf("'%s' is not a valid number. Please enter an integer between %d and %d.%n",
                        invalidInput, MIN_NUMBER, MAX_NUMBER);
                continue;
            }

            int guess = scanner.nextInt();
            if (guess < MIN_NUMBER || guess > MAX_NUMBER) {
                System.out.printf("Out of range! Please enter a number between %d and %d.%n",
                        MIN_NUMBER, MAX_NUMBER);
                continue;
            }

            return guess;
        }
    }
}
