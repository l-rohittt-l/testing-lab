/**
 * Day 03 - Interface Demo + Java 8 Enhancements + Lambda Introduction
 * Demonstrates:
 *   - Interface with abstract methods
 *   - Java 8: default methods and static methods in interfaces
 *   - Implementing multiple interfaces (Java's answer to multiple inheritance)
 *   - Functional interface + Lambda expression introduction
 */

// ── Basic Interface ───────────────────────────────────────────
interface Printable {
    // Abstract method — implementing class MUST provide a body
    void print();
}

// ── Interface with Java 8 enhancements ───────────────────────
interface Flyable {

    // Abstract method
    void fly();

    // Default method (Java 8) — has a body; can be overridden
    default void land() {
        System.out.println(getClass().getSimpleName() + " is landing (default behaviour).");
    }

    // Static method (Java 8) — called on the interface, not on objects
    static void showRule() {
        System.out.println("[Flyable Rule] All flying objects must have wings or engines.");
    }
}

// ── Another Interface ─────────────────────────────────────────
interface Swimmable {
    void swim();

    default void dive() {
        System.out.println(getClass().getSimpleName() + " is diving.");
    }
}

// ── Class implementing ONE interface ─────────────────────────
class Bird implements Flyable, Printable {

    private String name;

    public Bird(String name) { this.name = name; }

    @Override
    public void fly() {
        System.out.println(name + " flaps its wings and flies.");
    }

    @Override
    public void print() {
        System.out.println("Bird: " + name);
    }

    // Override default method
    @Override
    public void land() {
        System.out.println(name + " glides down and perches on a branch.");
    }
}

// ── Class implementing MULTIPLE interfaces ────────────────────
// Java doesn't support multiple class inheritance, but supports multiple interfaces
class Duck implements Flyable, Swimmable, Printable {

    private String name;

    public Duck(String name) { this.name = name; }

    @Override public void fly()   { System.out.println(name + " flaps and flies low."); }
    @Override public void swim()  { System.out.println(name + " paddles across the pond."); }
    @Override public void print() { System.out.println("Duck: " + name); }
}

// ── Functional Interface (exactly ONE abstract method) ────────
// @FunctionalInterface annotation is optional but recommended
@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);   // the single abstract method
    // You can still have default/static methods
}

// ── Main Demo ─────────────────────────────────────────────────
public class InterfaceDemo {

    public static void main(String[] args) {

        // ── Basic interface usage ─────────────────────────────
        System.out.println("=== Interface: Flyable + Printable ===");
        Bird eagle = new Bird("Eagle");
        eagle.fly();
        eagle.land();      // overridden default method
        eagle.print();

        // ── Static interface method ───────────────────────────
        System.out.println();
        Flyable.showRule();  // called on interface name, not on object

        // ── Multiple interfaces ───────────────────────────────
        System.out.println("\n=== Multiple Interfaces: Flyable + Swimmable + Printable ===");
        Duck donald = new Duck("Donald");
        donald.fly();
        donald.swim();
        donald.dive();     // inherited default method from Swimmable
        donald.land();     // inherited default method from Flyable
        donald.print();

        // ── Interface as a type (polymorphism) ────────────────
        System.out.println("\n=== Interface as Reference Type ===");
        Flyable f = new Bird("Sparrow");   // Bird IS-A Flyable
        f.fly();
        f.land();
        // f.print();   // ← compile error: Flyable doesn't have print()

        // ── Lambda Expressions (Java 8) ───────────────────────
        // A lambda is a short way to implement a Functional Interface.
        // Syntax: (parameters) -> expression   or   (parameters) -> { body }
        System.out.println("\n=== Lambda Expression (Functional Interface) ===");

        // Traditional anonymous class way:
        MathOperation addAnon = new MathOperation() {
            @Override
            public int operate(int a, int b) { return a + b; }
        };

        // Lambda way — same thing, much shorter:
        MathOperation add      = (a, b) -> a + b;
        MathOperation subtract = (a, b) -> a - b;
        MathOperation multiply = (a, b) -> a * b;
        MathOperation divide   = (a, b) -> (b != 0) ? a / b : 0;

        System.out.println("add(10, 3)      = " + add.operate(10, 3));       // 13
        System.out.println("subtract(10, 3) = " + subtract.operate(10, 3));  // 7
        System.out.println("multiply(10, 3) = " + multiply.operate(10, 3));  // 30
        System.out.println("divide(10, 3)   = " + divide.operate(10, 3));    // 3

        // Lambda with block body (multiple statements)
        MathOperation power = (a, b) -> {
            int result = 1;
            for (int i = 0; i < b; i++) result *= a;
            return result;
        };
        System.out.println("power(2, 8)     = " + power.operate(2, 8));      // 256

        // ── Built-in Functional Interfaces preview ────────────
        System.out.println("\n=== Built-in Functional Interfaces (Java 8) ===");
        // Runnable — no input, no output
        Runnable greet = () -> System.out.println("Hello from a lambda Runnable!");
        greet.run();

        // Comparator — used for sorting
        java.util.List<String> names = new java.util.ArrayList<>(
            java.util.Arrays.asList("Charlie", "Alice", "Bob"));
        names.sort((a, b) -> a.compareTo(b));  // lambda as Comparator
        System.out.println("Sorted names: " + names);
    }
}
