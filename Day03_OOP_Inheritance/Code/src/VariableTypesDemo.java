/**
 * Day 03 - Variable Types in Java
 * Demonstrates: instance variables, static variables, local variables,
 *               and the difference between them in terms of scope and memory.
 */
public class VariableTypesDemo {

    // ── Static Variable ───────────────────────────────────────
    // Belongs to the CLASS, not to any object.
    // Shared by all instances. Stored in Method Area of JVM.
    static int objectCount = 0;
    static final String COMPANY = "Wipro";  // static constant

    // ── Instance Variables ────────────────────────────────────
    // Belong to each OBJECT. Each instance has its own copy.
    // Stored in Heap memory. Default values: 0, null, false.
    private String name;      // default: null
    private int    salary;    // default: 0
    private boolean active;   // default: false

    // Constructor
    public VariableTypesDemo(String name, int salary) {
        // ── Local Variable ────────────────────────────────────
        // Declared inside a method/constructor/block.
        // No default value — MUST be initialised before use.
        // Stored on the Stack. Destroyed when the block exits.
        int bonus = salary / 10;          // local variable

        this.name   = name;
        this.salary = salary + bonus;     // using local variable
        this.active = true;
        objectCount++;                    // update shared counter
    }

    // Instance method — can access instance and static variables
    public void displayInfo() {
        // Local variable inside method
        String role = "SDET Trainee";     // local — exists only in this method
        System.out.printf("%-10s | salary=%-8d | active=%-5b | role=%s%n",
            name, salary, active, role);
    }

    // Static method — can ONLY access static variables directly
    public static void displayCount() {
        System.out.println("Objects created : " + objectCount);
        System.out.println("Company         : " + COMPANY);
        // System.out.println(name);  // ← compile error: cannot access instance var from static context
    }

    public static void main(String[] args) {

        System.out.println("=== Static Variable (shared across all objects) ===");
        System.out.println("Before any objects — count: " + VariableTypesDemo.objectCount);

        VariableTypesDemo emp1 = new VariableTypesDemo("Alice", 70000);
        VariableTypesDemo emp2 = new VariableTypesDemo("Bob",   80000);
        VariableTypesDemo emp3 = new VariableTypesDemo("Carol", 90000);

        // All three objects share the SAME objectCount
        System.out.println("After 3 objects — count: " + VariableTypesDemo.objectCount);

        System.out.println("\n=== Instance Variables (unique per object) ===");
        emp1.displayInfo();
        emp2.displayInfo();
        emp3.displayInfo();

        System.out.println("\n=== Static Method ===");
        VariableTypesDemo.displayCount();   // called on class, not on object

        System.out.println("\n=== Local Variable Scope ===");
        {
            // Block scope — localMsg only exists inside these braces
            String localMsg = "I exist only inside this block.";
            System.out.println(localMsg);
        }
        // System.out.println(localMsg);  // ← compile error: localMsg out of scope

        System.out.println("\n=== Default Values of Instance Variables ===");
        // Create object without setting salary to show defaults
        VariableTypesDemo blank = new VariableTypesDemo("Dave", 0);
        System.out.println("name   default : null → set via constructor");
        System.out.println("salary default : 0");
        System.out.println("active default : false → set to true in constructor");
        blank.displayInfo();

        System.out.println("\n=== Summary ===");
        System.out.printf("%-18s %-15s %-12s %-20s%n",
            "Variable Type", "Scope", "Memory", "Default Value");
        System.out.println("-".repeat(68));
        System.out.printf("%-18s %-15s %-12s %-20s%n",
            "Instance",  "Per object",    "Heap",        "0/null/false");
        System.out.printf("%-18s %-15s %-12s %-20s%n",
            "Static",    "Whole class",   "Method Area", "0/null/false");
        System.out.printf("%-18s %-15s %-12s %-20s%n",
            "Local",     "Method/block",  "Stack",       "None (must init)");
    }
}
