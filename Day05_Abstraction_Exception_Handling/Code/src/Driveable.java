/**
 * Day 05 - Interface with default and static methods (Java 8+)
 */
public interface Driveable {

    // Abstract method – must be implemented
    void drive();

    // Default method – can be overridden
    default void startEngine() {
        System.out.println("Engine started (default behaviour).");
    }

    // Static method – called on interface directly
    static void showDrivingRule() {
        System.out.println("Always wear a seatbelt.");
    }
}
