/**
 * Day 09 - Set: HashSet and TreeSet
 */
import java.util.*;

public class SetDemo {

    public static void main(String[] args) {

        // ── HashSet (no order, no duplicates) ─────────────────
        System.out.println("=== HashSet ===");
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Selenium");
        hashSet.add("TestNG");
        hashSet.add("Maven");
        hashSet.add("Selenium");  // duplicate – ignored
        System.out.println("HashSet: " + hashSet);

        // ── TreeSet (sorted order, no duplicates) ─────────────
        System.out.println("
=== TreeSet ===");
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(50);
        treeSet.add(10);
        treeSet.add(30);
        treeSet.add(10);  // duplicate – ignored
        System.out.println("TreeSet (sorted): " + treeSet);

        // ── Set operations ────────────────────────────────────
        System.out.println("
=== Set Operations ===");
        Set<String> a = new HashSet<>(Arrays.asList("A", "B", "C", "D"));
        Set<String> b = new HashSet<>(Arrays.asList("C", "D", "E", "F"));

        Set<String> union = new HashSet<>(a);
        union.addAll(b);
        System.out.println("Union       : " + new TreeSet<>(union));

        Set<String> intersection = new HashSet<>(a);
        intersection.retainAll(b);
        System.out.println("Intersection: " + new TreeSet<>(intersection));

        Set<String> difference = new HashSet<>(a);
        difference.removeAll(b);
        System.out.println("Difference  : " + new TreeSet<>(difference));
    }
}
