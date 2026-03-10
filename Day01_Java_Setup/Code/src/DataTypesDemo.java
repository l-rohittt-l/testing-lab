/**
 * Day 01 - Java Datatypes and Operators
 * Demonstrates: primitive types, type casting, arithmetic, comparison operators
 */
public class DataTypesDemo {

    public static void main(String[] args) {

        // ── Primitive Data Types ──────────────────────────────
        int age = 25;
        long population = 7_800_000_000L;
        double salary = 45000.75;
        float pi = 3.14f;
        char grade = 'A';
        boolean isActive = true;
        byte smallNum = 127;
        short mediumNum = 32000;

        System.out.println("=== Primitive Types ===");
        System.out.println("int age       : " + age);
        System.out.println("long pop      : " + population);
        System.out.println("double salary : " + salary);
        System.out.println("float pi      : " + pi);
        System.out.println("char grade    : " + grade);
        System.out.println("boolean       : " + isActive);
        System.out.println("byte smallNum : " + smallNum);
        System.out.println("short medium  : " + mediumNum);

        // ── Arithmetic Operators ──────────────────────────────
        System.out.println("\n=== Arithmetic ===");
        System.out.println("10 + 3 = " + (10 + 3));
        System.out.println("10 - 3 = " + (10 - 3));
        System.out.println("10 * 3 = " + (10 * 3));
        System.out.println("10 / 3 = " + (10 / 3));   // integer division
        System.out.println("10 % 3 = " + (10 % 3));   // modulo

        // ── Type Casting ──────────────────────────────────────
        System.out.println("\n=== Type Casting ===");
        double d = 9.99;
        int i = (int) d;  // explicit narrowing cast
        System.out.println("double 9.99 cast to int: " + i);

        int x = 100;
        double y = x;     // implicit widening cast
        System.out.println("int 100 widened to double: " + y);

        // ── Control Flow ──────────────────────────────────────
        System.out.println("\n=== Control Flow ===");
        for (int n = 1; n <= 5; n++) {
            if (n % 2 == 0) {
                System.out.println(n + " is even");
            } else {
                System.out.println(n + " is odd");
            }
        }

        // ── Array ─────────────────────────────────────────────
        System.out.println("\n=== Array ===");
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        System.out.println("Array sum: " + sum);
    }
}
