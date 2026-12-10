package task2;

import java.util.Scanner;

public class TextToolkit {

    public static void main(String[] args) {
        System.out.println("=== Text Toolkit ===");

        try (Scanner scanner = new Scanner(System.in)) {
            String sentence = readSentence(scanner);
            if (sentence == null) {
                System.out.println("No input received. Exiting.");
                return;
            }

            String reversed = reverseText(sentence);
            boolean palindrome = isPalindrome(sentence);
            int vowelCount = countVowels(sentence);
            String longestWord = findLongestWord(sentence);

            printReport(sentence, reversed, palindrome, vowelCount, longestWord);
        }
    }

    private static String readSentence(Scanner scanner) {
        while (true) {
            System.out.print("Enter a sentence: ");
            if (!scanner.hasNextLine()) {
                return null;
            }
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please enter a sentence.");
        }
    }

    private static String reverseText(String text) {
        return new StringBuilder(text).reverse().toString();
    }

    private static boolean isPalindrome(String text) {
        StringBuilder cleaned = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                cleaned.append(Character.toLowerCase(ch));
            }
        }

        if (cleaned.isEmpty()) {
            return false;
        }

        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private static int countVowels(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

    private static String findLongestWord(String text) {
        String[] words = text.split("[^\\p{L}\\p{Nd}]+");
        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    private static void printReport(
            String original,
            String reversed,
            boolean palindrome,
            int vowelCount,
            String longestWord) {
        System.out.println("\n--- Text Analysis Results ---");
        System.out.println("Original      : " + original);
        System.out.println("Reversed      : " + reversed);
        System.out.println("Palindrome    : " + (palindrome ? "Yes" : "No"));
        System.out.println("Vowel Count   : " + vowelCount);
        if (longestWord.isEmpty()) {
            System.out.println("Longest Word  : None");
        } else {
            System.out.printf("Longest Word  : %s (%d characters)%n",
                    longestWord, longestWord.length());
        }
    }
}
