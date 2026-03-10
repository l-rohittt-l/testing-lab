/**
 * Day 03 - Abstract Class Demo
 * Demonstrates: abstract class, abstract methods, concrete methods,
 *               and why you cannot instantiate an abstract class.
 *
 * Rule: If a class has even ONE abstract method, the class must be abstract.
 *       Subclasses MUST implement all abstract methods, or be abstract themselves.
 */

// ── Abstract Class ────────────────────────────────────────────
abstract class Shape {

    protected String color;

    // Constructor of abstract class (called via super() from subclass)
    public Shape(String color) {
        this.color = color;
    }

    // Abstract methods — no body, subclass MUST implement
    public abstract double area();
    public abstract double perimeter();
    public abstract String shapeName();

    // Concrete method — shared by all subclasses (can be overridden)
    public void display() {
        System.out.printf("%-12s | color=%-7s | area=%8.2f | perimeter=%7.2f%n",
            shapeName(), color, area(), perimeter());
    }

    // Concrete method using abstract method — Template Method pattern
    public String describe() {
        return shapeName() + " with area " + String.format("%.2f", area());
    }
}

// ── Concrete Subclass 1 ───────────────────────────────────────
class Circle extends Shape {

    private double radius;

    public Circle(String color, double radius) {
        super(color);          // call abstract class constructor
        this.radius = radius;
    }

    @Override public double area()      { return Math.PI * radius * radius; }
    @Override public double perimeter() { return 2 * Math.PI * radius; }
    @Override public String shapeName() { return "Circle"; }
}

// ── Concrete Subclass 2 ───────────────────────────────────────
class Rectangle extends Shape {

    private double width, height;

    public Rectangle(String color, double width, double height) {
        super(color);
        this.width  = width;
        this.height = height;
    }

    @Override public double area()      { return width * height; }
    @Override public double perimeter() { return 2 * (width + height); }
    @Override public String shapeName() { return "Rectangle"; }
}

// ── Concrete Subclass 3 ───────────────────────────────────────
class Triangle extends Shape {

    private double a, b, c;

    public Triangle(String color, double a, double b, double c) {
        super(color);
        this.a = a; this.b = b; this.c = c;
    }

    @Override public double area() {
        double s = (a + b + c) / 2;   // Heron's formula
        return Math.sqrt(s * (s-a) * (s-b) * (s-c));
    }
    @Override public double perimeter() { return a + b + c; }
    @Override public String shapeName() { return "Triangle"; }
}

// ── Main Demo Class ───────────────────────────────────────────
public class AbstractClassDemo {

    public static void main(String[] args) {

        // Shape shape = new Shape("Red");  // ← compile error: cannot instantiate abstract class

        // Create concrete subclass objects
        Shape c = new Circle("Red",     7.0);
        Shape r = new Rectangle("Blue", 4.0, 6.0);
        Shape t = new Triangle("Green", 3.0, 4.0, 5.0);

        System.out.println("=== Abstract Class: Shape Hierarchy ===");
        System.out.printf("%-12s | %-7s | %-8s | %s%n",
            "Shape", "Color", "Area", "Perimeter");
        System.out.println("-".repeat(52));

        // Polymorphism: same method call, different behaviour
        Shape[] shapes = { c, r, t };
        for (Shape s : shapes) {
            s.display();
        }

        System.out.println("\n=== describe() uses abstract method internally ===");
        for (Shape s : shapes) {
            System.out.println("  " + s.describe());
        }

        System.out.println("\n=== Abstract class reference, concrete object ===");
        Shape unknown = new Circle("Purple", 3.0);
        System.out.println("Type    : " + unknown.shapeName());
        System.out.println("Area    : " + String.format("%.4f", unknown.area()));
        System.out.println("Is Circle? " + (unknown instanceof Circle));

        System.out.println("\n=== Total area of all shapes ===");
        double total = 0;
        for (Shape s : shapes) total += s.area();
        System.out.printf("Total area = %.2f%n", total);
    }
}
