/**
 * Day 01 - First Java Program
 * Demonstrates: class structure, main method, System.out.println
 */
public class HelloWorld {

    public static void main(String[] args) {
        // Print to console
        System.out.println("Hello, Wipro Training!");
        System.out.println("Welcome to Java Programming.");

        // Command-line arguments demo
        if (args.length > 0) {
            System.out.println("Argument passed: " + args[0]);
        } else {
            System.out.println("No arguments passed.");
        }
    }
}
