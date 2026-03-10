/**
 * Day 04 - Method Overloading (Compile-time Polymorphism)
 */
public class Calculator {

    // Overloaded add() methods – same name, different parameters
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public String add(String a, String b) {
        return a + b;  // string concatenation
    }
}
