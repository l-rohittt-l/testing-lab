/**
 * Day 05 - Exception Handling
 * Demonstrates: try-catch-finally, throw, throws, checked vs unchecked
 */
public class ExceptionDemo {

    // Method that declares a checked exception with 'throws'
    public static int divide(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return a / b;
    }

    // Method demonstrating multiple exception types
    public static void parseAndAccess(String[] arr, int index, String numStr) {
        try {
            int parsed = Integer.parseInt(numStr);          // may throw NumberFormatException
            System.out.println("Parsed number: " + parsed);
            System.out.println("Array element: " + arr[index]);  // may throw ArrayIndexOutOfBoundsException
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: index " + index + " is out of range.");
        } finally {
            System.out.println("finally block always executes.");
        }
    }

    public static void main(String[] args) {

        // ── try-catch with throw ──────────────────────────────
        System.out.println("=== Division ===");
        try {
            System.out.println("10 / 2 = " + divide(10, 2));
            System.out.println("10 / 0 = " + divide(10, 0));  // throws exception
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // ── Multiple exceptions + finally ────────────────────
        System.out.println("
=== Multiple Exceptions ===");
        String[] names = {"Alice", "Bob", "Carol"};
        parseAndAccess(names, 1, "42");     // success
        parseAndAccess(names, 10, "42");    // ArrayIndexOutOfBounds
        parseAndAccess(names, 0, "abc");    // NumberFormatException

        // ── NullPointerException ──────────────────────────────
        System.out.println("
=== NullPointerException ===");
        try {
            String s = null;
            System.out.println(s.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException caught.");
        }
    }
}
