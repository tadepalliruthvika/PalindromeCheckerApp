public class UsePalindromeCheckerApp {

    // Function to check palindrome ignoring case and spaces
    public static boolean isPalindrome(String str) {
        // Normalize string: remove spaces and convert to lowercase
        String normalized = str.replaceAll("\\s+", "").toLowerCase();

        // Use two-pointer technique
        int start = 0;
        int end = normalized.length() - 1;

        while (start < end) {
            if (normalized.charAt(start) != normalized.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }

    public static void main(String[] args) {
        String word = "A man a plan a canal Panama";

        if (isPalindrome(word)) {
            System.out.println("The string \"" + word + "\" is a Palindrome (case-insensitive & space-ignored).");
        } else {
            System.out.println("The string \"" + word + "\" is NOT a Palindrome.");
        }
    }
}