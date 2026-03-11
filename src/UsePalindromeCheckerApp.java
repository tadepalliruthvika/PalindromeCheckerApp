public class UsePalindromeCheckerApp {

    // Recursive function to check palindrome
    public static boolean isPalindrome(String str, int start, int end) {
        // Base case: if start >= end, string is a palindrome
        if (start >= end) {
            return true;
        }

        // If characters at start and end don't match
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }

        // Recurse for remaining substring
        return isPalindrome(str, start + 1, end - 1);
    }

    public static void main(String[] args) {
        String word = "radar";

        // Call recursive function
        if (isPalindrome(word, 0, word.length() - 1)) {
            System.out.println("The string \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + word + "\" is NOT a Palindrome.");
        }
    }
}