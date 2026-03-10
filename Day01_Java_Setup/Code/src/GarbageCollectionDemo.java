/**
 * Day 01 - Garbage Collection Demo
 * Demonstrates: object eligibility for GC, System.gc(), finalize(),
 * and the concept of reference types (strong, weak with null).
 *
 * Key points:
 *   - Java manages heap memory automatically.
 *   - An object becomes GC-eligible when no live reference points to it.
 *   - System.gc() is a suggestion — the JVM decides when to actually collect.
 *   - finalize() (deprecated in Java 9+) was called before an object was collected.
 */
public class GarbageCollectionDemo {

    private String name;

    public GarbageCollectionDemo(String name) {
        this.name = name;
        System.out.println("  Created : " + name);
    }

    /**
     * finalize() is called by GC before collecting the object.
     * Deprecated since Java 9 — shown here for learning purposes only.
     * Do NOT rely on finalize() in production code.
     */
    @Override
    @SuppressWarnings("deprecation")
    protected void finalize() {
        System.out.println("  GC collected: " + name);
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== Object Creation ===");
        GarbageCollectionDemo obj1 = new GarbageCollectionDemo("Object-1");
        GarbageCollectionDemo obj2 = new GarbageCollectionDemo("Object-2");
        GarbageCollectionDemo obj3 = new GarbageCollectionDemo("Object-3");

        System.out.println("\n=== Making objects GC-eligible ===");

        // obj1: set to null → no reference → eligible for GC
        obj1 = null;
        System.out.println("  obj1 set to null (eligible for GC)");

        // obj2: reassigned → original object loses its reference
        obj2 = new GarbageCollectionDemo("Object-2-new");
        System.out.println("  obj2 reassigned (original Object-2 eligible for GC)");

        // obj3 still has a reference → NOT eligible yet
        System.out.println("  obj3 still referenced → NOT eligible");

        System.out.println("\n=== Requesting GC ===");
        System.gc();              // suggest JVM runs GC (not guaranteed immediately)
        Thread.sleep(500);        // give GC a moment to run

        System.out.println("\n=== Anonymous Object (immediately eligible) ===");
        // This object has no variable assigned to it → eligible for GC right after creation
        new GarbageCollectionDemo("Anonymous");
        System.gc();
        Thread.sleep(500);

        System.out.println("\n=== Circular Reference (still collected by modern GC) ===");
        // Modern JVMs use reachability analysis, not reference counting,
        // so circular references are collected correctly.
        circularReferenceExample();
        System.gc();
        Thread.sleep(500);

        System.out.println("\n=== Summary ===");
        System.out.println("  obj3 is still alive: " + obj3.name);
        System.out.println("  Java GC runs automatically — no need to free memory manually.");
        System.out.println("  Heap memory is reclaimed when objects are unreachable.");
    }

    static void circularReferenceExample() {
        GarbageCollectionDemo a = new GarbageCollectionDemo("Circular-A");
        GarbageCollectionDemo b = new GarbageCollectionDemo("Circular-B");
        // a and b would reference each other, but once this method returns,
        // both are unreachable and eligible for GC regardless of circular refs.
        System.out.println("  Circular refs created inside method scope.");
        // a and b go out of scope when method exits
    }
}
