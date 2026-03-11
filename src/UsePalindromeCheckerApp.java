import java.util.Stack;
import java.util.Deque;
import java.util.LinkedList;

public class UsePalindromeCheckerApp {

    // Stack-based palindrome checker
    public static boolean stackPalindrome(String str) {
        String normalized = str.replaceAll("\\s+", "").toLowerCase();
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < normalized.length(); i++) stack.push(normalized.charAt(i));
        for (int i = 0; i < normalized.length(); i++) {
            if (normalized.charAt(i) != stack.pop()) return false;
        }
        return true;
    }

    // Deque-based palindrome checker
    public static boolean dequePalindrome(String str) {
        String normalized = str.replaceAll("\\s+", "").toLowerCase();
        Deque<Character> deque = new LinkedList<>();
        for (int i = 0; i < normalized.length(); i++) deque.addLast(normalized.charAt(i));
        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) return false;
        }
        return true;
    }

    // Two-pointer string-based palindrome checker
    public static boolean twoPointerPalindrome(String str) {
        String normalized = str.replaceAll("\\s+", "").toLowerCase();
        int start = 0, end = normalized.length() - 1;
        while (start < end) {
            if (normalized.charAt(start) != normalized.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {
        String word = "A man a plan a canal Panama";

        // Stack-based
        long startTime = System.nanoTime();
        boolean stackResult = stackPalindrome(word);
        long stackTime = System.nanoTime() - startTime;

        // Deque-based
        startTime = System.nanoTime();
        boolean dequeResult = dequePalindrome(word);
        long dequeTime = System.nanoTime() - startTime;

        // Two-pointer
        startTime = System.nanoTime();
        boolean twoPointerResult = twoPointerPalindrome(word);
        long twoPointerTime = System.nanoTime() - startTime;

        // Print results
        System.out.println("Palindrome check results for \"" + word + "\":");
        System.out.println("Stack-based: " + stackResult + " (Time: " + stackTime + " ns)");
        System.out.println("Deque-based: " + dequeResult + " (Time: " + dequeTime + " ns)");
        System.out.println("Two-pointer : " + twoPointerResult + " (Time: " + twoPointerTime + " ns)");
    }
}