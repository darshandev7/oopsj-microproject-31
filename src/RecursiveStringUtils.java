
/**
 * Project: Recursive String Utilities
 * Statement No: 31
 * Course: OOP with Java (1BCS302)
 *
 * This class performs string operations using recursion.
 */
public class RecursiveStringUtils {

    // Private constructor to prevent object creation.
    private RecursiveStringUtils() {
    }

    // 1. Reverse a string using recursion.
    public static String reverse(String text) {

        // Base case
        if (text == null || text.length() <= 1) {
            return text;
        }

        // Recursive case
        return reverse(text.substring(1)) + text.charAt(0);
    }

    // 2. Check whether a string is a palindrome.
    public static boolean isPalindrome(String text) {

        if (text == null) {
            return false;
        }

        return checkPalindrome(text, 0, text.length() - 1);
    }

    // Recursive helper method for palindrome checking.
    private static boolean checkPalindrome(
            String text, int left, int right) {

        // Base case
        if (left >= right) {
            return true;
        }

        // Skip spaces and special characters.
        if (!Character.isLetterOrDigit(text.charAt(left))) {
            return checkPalindrome(text, left + 1, right);
        }

        if (!Character.isLetterOrDigit(text.charAt(right))) {
            return checkPalindrome(text, left, right - 1);
        }

        // Compare characters without case sensitivity.
        if (Character.toLowerCase(text.charAt(left))
                != Character.toLowerCase(text.charAt(right))) {
            return false;
        }

        // Recursive case
        return checkPalindrome(text, left + 1, right - 1);
    }

    // 3. Count vowels using recursion.
    public static int countVowels(String text) {

        // Base case
        if (text == null || text.isEmpty()) {
            return 0;
        }

        return countVowels(text, 0);
    }

    // Recursive helper method for counting vowels.
    private static int countVowels(String text, int index) {

        // Base case
        if (index == text.length()) {
            return 0;
        }

        char ch = Character.toLowerCase(text.charAt(index));

        int count = isVowel(ch) ? 1 : 0;

        // Recursive case
        return count + countVowels(text, index + 1);
    }

    // Check whether a character is a vowel.
    private static boolean isVowel(char ch) {

        return ch == 'a' || ch == 'e' ||
               ch == 'i' || ch == 'o' ||
               ch == 'u';
    }
}
