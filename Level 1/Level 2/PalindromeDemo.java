// PalindromeChecker class
class PalindromeChecker {
    // Attribute
    String text;

    // Constructor to initialize text
    PalindromeChecker(String text) {
        this.text = text;
    }

    // Method to check if text is palindrome
    boolean isPalindrome() {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }
        return text.equalsIgnoreCase(reversed); // Ignore case
    }

    // Method to display result
    void displayResult() {
        if (isPalindrome()) {
            System.out.println(text + " is a Palindrome.");
        } else {
            System.out.println(text + " is NOT a Palindrome.");
        }
    }
}

// Main class
public class PalindromeDemo {
    public static void main(String[] args) {
        // Create objects and test
        PalindromeChecker p1 = new PalindromeChecker("Level");
        PalindromeChecker p2 = new PalindromeChecker("Hello");

        p1.displayResult();
        p2.displayResult();
    }
}
