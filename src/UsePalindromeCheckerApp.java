import java.util.Stack;

public class UsePalindromeCheckerApp {

    // PalindromeChecker class encapsulates the palindrome logic
    static class PalindromeChecker {

        // Method to check palindrome using Stack
        public boolean checkPalindrome(String str) {
            if (str == null) return false;

            // Normalize string: remove spaces & lowercase
            String normalized = str.replaceAll("\\s+", "").toLowerCase();

            Stack<Character> stack = new Stack<>();
            for (int i = 0; i < normalized.length(); i++) {
                stack.push(normalized.charAt(i));
            }

            for (int i = 0; i < normalized.length(); i++) {
                if (normalized.charAt(i) != stack.pop()) {
                    return false;
                }
            }

            return true;
        }
    }

    public static void main(String[] args) {

        String word = "Madam";

        // Create an object of PalindromeChecker
        PalindromeChecker checker = new PalindromeChecker();

        // Use the object's method to check palindrome
        if (checker.checkPalindrome(word)) {
            System.out.println("The string \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + word + "\" is NOT a Palindrome.");
        }
    }
}