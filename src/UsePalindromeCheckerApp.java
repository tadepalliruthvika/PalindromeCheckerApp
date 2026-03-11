import java.util.Deque;
import java.util.LinkedList;
import java.util.Stack;

// Strategy interface
interface PalindromeStrategy {
    boolean isPalindrome(String str);
}

// Stack-based implementation
class StackStrategy implements PalindromeStrategy {
    @Override
    public boolean isPalindrome(String str) {
        if (str == null) return false;
        String normalized = str.replaceAll("\\s+", "").toLowerCase();
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < normalized.length(); i++) {
            stack.push(normalized.charAt(i));
        }
        for (int i = 0; i < normalized.length(); i++) {
            if (normalized.charAt(i) != stack.pop()) return false;
        }
        return true;
    }
}

// Deque-based implementation
class DequeStrategy implements PalindromeStrategy {
    @Override
    public boolean isPalindrome(String str) {
        if (str == null) return false;
        String normalized = str.replaceAll("\\s+", "").toLowerCase();
        Deque<Character> deque = new LinkedList<>();
        for (int i = 0; i < normalized.length(); i++) {
            deque.addLast(normalized.charAt(i));
        }
        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) return false;
        }
        return true;
    }
}

// Context class
class PalindromeCheckerContext {
    private PalindromeStrategy strategy;

    public PalindromeCheckerContext(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean check(String str) {
        return strategy.isPalindrome(str);
    }
}

public class UsePalindromeCheckerApp {
    public static void main(String[] args) {
        String word = "No lemon no melon";

        // Choose a strategy dynamically
        PalindromeCheckerContext checker = new PalindromeCheckerContext(new StackStrategy());

        // Check palindrome using Stack strategy
        if (checker.check(word)) {
            System.out.println("Using Stack Strategy: \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("Using Stack Strategy: \"" + word + "\" is NOT a Palindrome.");
        }

        // Switch to Deque strategy at runtime
        checker.setStrategy(new DequeStrategy());
        if (checker.check(word)) {
            System.out.println("Using Deque Strategy: \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("Using Deque Strategy: \"" + word + "\" is NOT a Palindrome.");
        }
    }
}