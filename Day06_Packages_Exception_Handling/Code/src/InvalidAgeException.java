/**
 * Day 06 - Custom Unchecked Exception
 * Extends RuntimeException (unchecked)
 */
public class InvalidAgeException extends RuntimeException {

    public InvalidAgeException(int age) {
        super("Invalid age: " + age + ". Age must be between 18 and 60.");
    }
}
