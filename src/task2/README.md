# Task 2 — Text Toolkit

## Goal
Take a sentence as input and display four results together: reversed sentence, palindrome check, vowel count, and longest word.

## Implementation
* **File:** [`TextToolkit.java`](TextToolkit.java)
* **Key Features:**
  * Prompts until a non-empty sentence is entered (and handles closed input cleanly).
  * Reverses the full sentence.
  * Checks whether the sentence is a palindrome while ignoring case, spaces, and punctuation.
  * Counts vowels (`a, e, i, o, u`, case-insensitive).
  * Extracts words cleanly (ignoring punctuation) to find the longest word and its character count.

## How to Run
* **IntelliJ IDEA:** Open [`TextToolkit.java`](TextToolkit.java) and click **Run**.
* **Command Line:**
  ```powershell
  javac -d out src/task2/TextToolkit.java
  java -cp out task2.TextToolkit
  ```

## Sample Output
```text
=== Text Toolkit ===
Enter a sentence: Was it a car or a cat I saw?

--- Text Analysis Results ---
Original      : Was it a car or a cat I saw?
Reversed      : ?was I tac a ro rac a ti saW
Palindrome    : Yes
Vowel Count   : 9
Longest Word  : Was (3 characters)
```

## Reflection
* **What I built:** A console-based text-analysis tool (`task2.TextToolkit`) that reverses text, checks palindromes, counts vowels, and finds the longest word.
* **What broke:** _Add any issue you noticed while testing/reviewing._
* **What I'd do differently:** _Add what you'd improve next._
