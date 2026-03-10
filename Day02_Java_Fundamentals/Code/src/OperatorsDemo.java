/**
 * Day 02 - Operators in Java
 * Demonstrates: arithmetic, relational, logical, bitwise,
 *               shift, compound assignment, and ternary operators.
 */
public class OperatorsDemo {

    public static void main(String[] args) {

        // ── Arithmetic Operators ──────────────────────────────
        System.out.println("=== Arithmetic Operators ===");
        int a = 10, b = 3;
        System.out.println("a + b  = " + (a + b));   // 13
        System.out.println("a - b  = " + (a - b));   // 7
        System.out.println("a * b  = " + (a * b));   // 30
        System.out.println("a / b  = " + (a / b));   // 3  (integer division, truncates)
        System.out.println("a % b  = " + (a % b));   // 1  (remainder)
        System.out.println("a++ (post): " + a++);    // prints 10, then a becomes 11
        System.out.println("++a (pre) : " + ++a);    // a becomes 12, then prints 12

        // ── Relational (Comparison) Operators ─────────────────
        System.out.println("\n=== Relational Operators ===");
        int x = 5, y = 8;
        System.out.println("x > y  : " + (x > y));    // false
        System.out.println("x < y  : " + (x < y));    // true
        System.out.println("x >= 5 : " + (x >= 5));   // true
        System.out.println("x <= 4 : " + (x <= 4));   // false
        System.out.println("x == y : " + (x == y));   // false
        System.out.println("x != y : " + (x != y));   // true

        // ── Logical Operators ─────────────────────────────────
        System.out.println("\n=== Logical Operators ===");
        boolean isAdult = true;
        boolean hasID   = false;
        System.out.println("isAdult && hasID  : " + (isAdult && hasID));   // false (both must be true)
        System.out.println("isAdult || hasID  : " + (isAdult || hasID));   // true  (at least one true)
        System.out.println("!isAdult          : " + (!isAdult));            // false (negation)

        // Short-circuit: right side not evaluated if result already known
        int counter = 0;
        boolean result = false && (++counter > 0); // counter never incremented
        System.out.println("Short-circuit &&  : counter = " + counter);    // 0

        // ── Bitwise Operators ─────────────────────────────────
        System.out.println("\n=== Bitwise Operators ===");
        int p = 0b1010;  // 10 in binary
        int q = 0b1100;  // 12 in binary
        System.out.println("p       = " + Integer.toBinaryString(p) + " (" + p + ")");
        System.out.println("q       = " + Integer.toBinaryString(q) + " (" + q + ")");
        System.out.println("p & q   = " + Integer.toBinaryString(p & q)  + " (" + (p & q)  + ")"); // AND:  1000 = 8
        System.out.println("p | q   = " + Integer.toBinaryString(p | q)  + " (" + (p | q)  + ")"); // OR:   1110 = 14
        System.out.println("p ^ q   = " + Integer.toBinaryString(p ^ q)  + " (" + (p ^ q)  + ")"); // XOR:  0110 = 6
        System.out.println("~p      = " + (~p));                                                      // NOT: -11

        // ── Shift Operators ───────────────────────────────────
        System.out.println("\n=== Shift Operators ===");
        int n = 8;   // binary: 1000
        System.out.println("n        = " + n);
        System.out.println("n << 1   = " + (n << 1));   // left shift  = multiply by 2 = 16
        System.out.println("n >> 1   = " + (n >> 1));   // right shift = divide by 2   = 4
        System.out.println("n >>> 1  = " + (n >>> 1));  // unsigned right shift        = 4

        // ── Compound Assignment Operators ─────────────────────
        System.out.println("\n=== Compound Assignment ===");
        int val = 20;
        System.out.println("Initial  : " + val);
        val += 5;  System.out.println("val += 5 : " + val);  // 25
        val -= 3;  System.out.println("val -= 3 : " + val);  // 22
        val *= 2;  System.out.println("val *= 2 : " + val);  // 44
        val /= 4;  System.out.println("val /= 4 : " + val);  // 11
        val %= 3;  System.out.println("val %= 3 : " + val);  // 2

        // ── Ternary Operator ──────────────────────────────────
        System.out.println("\n=== Ternary Operator (condition ? true : false) ===");
        int score = 72;
        String grade = (score >= 75) ? "Pass" : "Fail";
        System.out.println("Score " + score + " -> " + grade);   // Fail

        int num1 = 15, num2 = 9;
        int max = (num1 > num2) ? num1 : num2;
        System.out.println("Max of " + num1 + " and " + num2 + " = " + max);  // 15

        // Nested ternary (use sparingly — reduces readability)
        int marks = 85;
        String letterGrade = (marks >= 90) ? "A" : (marks >= 75) ? "B" : (marks >= 60) ? "C" : "F";
        System.out.println("marks=" + marks + " -> Grade: " + letterGrade);   // B

        // ── Operator Precedence demo ──────────────────────────
        System.out.println("\n=== Operator Precedence ===");
        int res1 = 2 + 3 * 4;        // * before +  → 2 + 12 = 14
        int res2 = (2 + 3) * 4;      // () first    → 5 * 4  = 20
        System.out.println("2 + 3 * 4    = " + res1);   // 14
        System.out.println("(2 + 3) * 4  = " + res2);   // 20
    }
}
