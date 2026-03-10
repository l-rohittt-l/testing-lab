/**
 * Day 04 - Polymorphism Demo (main class)
 * Runtime polymorphism: method overriding via abstract class
 * Compile-time polymorphism: method overloading
 */
public class PolymorphismDemo {

    public static void main(String[] args) {

        // ── Runtime Polymorphism ──────────────────────────────
        System.out.println("=== Runtime Polymorphism (Method Overriding) ===");
        Shape[] shapes = {
            new Circle("Red",    5.0),
            new Rectangle("Blue", 4.0, 6.0),
            new Triangle("Green", 3.0, 4.0, 5.0)
        };

        for (Shape s : shapes) {
            s.display();  // calls the correct overridden method at runtime
        }

        // ── Compile-time Polymorphism ─────────────────────────
        System.out.println("
=== Compile-time Polymorphism (Method Overloading) ===");
        Calculator calc = new Calculator();
        System.out.println("add(int, int)         : " + calc.add(5, 3));
        System.out.println("add(double, double)   : " + calc.add(5.5, 3.2));
        System.out.println("add(int, int, int)    : " + calc.add(1, 2, 3));
        System.out.println("add(String, String)   : " + calc.add("Hello, ", "World!"));

        // ── Upcasting and Downcasting ─────────────────────────
        System.out.println("
=== Upcasting / Downcasting ===");
        Shape s = new Circle("Purple", 7.0);  // upcast (implicit)
        System.out.println("Area (via Shape ref): " + String.format("%.2f", s.area()));

        if (s instanceof Circle) {
            Circle c = (Circle) s;  // downcast (explicit)
            System.out.println("Downcast successful: " + c.getClass().getSimpleName());
        }
    }
}
