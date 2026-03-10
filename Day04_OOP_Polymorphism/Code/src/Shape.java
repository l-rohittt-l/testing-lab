/**
 * Day 04 - Abstract base class Shape
 */
public abstract class Shape {

    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    // Abstract method – every shape must implement this
    public abstract double area();
    public abstract double perimeter();

    // Concrete method shared by all shapes
    public void display() {
        System.out.printf("%-12s | color=%-8s | area=%.2f | perimeter=%.2f%n",
            getClass().getSimpleName(), color, area(), perimeter());
    }
}
