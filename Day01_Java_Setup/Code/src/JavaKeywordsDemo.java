/**
 * Day 01 - Java Keywords Demo
 * Demonstrates usage of the most important Java reserved keywords.
 * Keywords cannot be used as variable names, class names, or method names.
 */
public class JavaKeywordsDemo {

    // ── 'static' keyword ──────────────────────────────────────
    // static members belong to the class, not to any instance
    static int instanceCount = 0;

    // ── 'final' keyword ───────────────────────────────────────
    // final variable = constant (cannot be reassigned)
    final String TRAINING_NAME = "Wipro SDET";

    // ── 'this' keyword ────────────────────────────────────────
    // 'this' refers to the current object instance
    String name;

    public JavaKeywordsDemo(String name) {
        this.name = name;          // 'this.name' = instance field, 'name' = constructor param
        instanceCount++;
    }

    // ── 'instanceof' keyword ──────────────────────────────────
    // checks if an object is an instance of a given type
    static void checkType(Object obj) {
        if (obj instanceof String) {
            System.out.println("  It is a String: " + obj);
        } else if (obj instanceof Integer) {
            System.out.println("  It is an Integer: " + obj);
        } else {
            System.out.println("  Unknown type: " + obj.getClass().getSimpleName());
        }
    }

    // ── 'static' method ───────────────────────────────────────
    // can be called without creating an object
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        // ── 'new' keyword ─────────────────────────────────────
        // creates a new object on the heap
        JavaKeywordsDemo obj1 = new JavaKeywordsDemo("Alice");
        JavaKeywordsDemo obj2 = new JavaKeywordsDemo("Bob");
        System.out.println("=== 'static' instanceCount: " + instanceCount); // 2

        // ── 'final' variable ──────────────────────────────────
        final int MAX_SCORE = 100;
        System.out.println("\n=== 'final' constant: MAX_SCORE = " + MAX_SCORE);
        // MAX_SCORE = 200;  // ← compile error: cannot assign to final variable

        // ── 'this' via method call ────────────────────────────
        System.out.println("\n=== 'this': obj1.name = " + obj1.name);

        // ── 'instanceof' ──────────────────────────────────────
        System.out.println("\n=== 'instanceof' checks:");
        checkType("Hello");
        checkType(42);
        checkType(3.14);

        // ── 'null' keyword ────────────────────────────────────
        String s = null;   // null means "no object reference"
        System.out.println("\n=== 'null': s = " + s);
        System.out.println("  s == null : " + (s == null));

        // ── 'void' keyword ────────────────────────────────────
        // void means a method returns nothing
        System.out.println("\n=== 'static' + 'void' method: add(5,3) = " + add(5, 3));

        // ── 'break' and 'continue' ────────────────────────────
        System.out.println("\n=== 'break': stop loop at 3");
        for (int i = 1; i <= 10; i++) {
            if (i > 3) break;
            System.out.print("  " + i);
        }
        System.out.println();

        System.out.println("=== 'continue': skip multiples of 3");
        for (int i = 1; i <= 9; i++) {
            if (i % 3 == 0) continue;
            System.out.print("  " + i);
        }
        System.out.println();

        // ── 'return' keyword ──────────────────────────────────
        System.out.println("\n=== 'return': early exit from method");
        System.out.println("  findFirst(7) = " + findFirst(new int[]{2, 5, 7, 9}, 7));
        System.out.println("  findFirst(4) = " + findFirst(new int[]{2, 5, 7, 9}, 4));

        // ── Command-line arguments ('args') ───────────────────
        System.out.println("\n=== Command-line args (args[]):");
        if (args.length == 0) {
            System.out.println("  Run as: java JavaKeywordsDemo Alice 25");
        } else {
            for (int i = 0; i < args.length; i++) {
                System.out.println("  args[" + i + "] = " + args[i]);
            }
        }
    }

    // ── 'return' in a non-void method ─────────────────────────
    static int findFirst(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;   // exit immediately when found
            }
        }
        return -1;  // not found
    }
}
