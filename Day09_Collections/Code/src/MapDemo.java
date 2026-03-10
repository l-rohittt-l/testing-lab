/**
 * Day 09 - Map: HashMap and TreeMap
 */
import java.util.*;

public class MapDemo {

    public static void main(String[] args) {

        // ── HashMap ───────────────────────────────────────────
        System.out.println("=== HashMap ===");
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 92);
        scores.put("Bob",   78);
        scores.put("Carol", 85);
        scores.put("Alice", 95);  // updates existing key
        System.out.println("Map       : " + scores);
        System.out.println("Get Alice : " + scores.get("Alice"));
        System.out.println("ContainsKey Bob: " + scores.containsKey("Bob"));
        scores.remove("Bob");
        System.out.println("After remove Bob: " + scores);

        // Iterate entrySet
        System.out.println("
Iterating:");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        // ── TreeMap (sorted by key) ───────────────────────────
        System.out.println("
=== TreeMap (sorted keys) ===");
        Map<String, String> capitals = new TreeMap<>();
        capitals.put("India",  "New Delhi");
        capitals.put("France", "Paris");
        capitals.put("Japan",  "Tokyo");
        capitals.put("Brazil", "Brasilia");
        capitals.forEach((country, capital) ->
            System.out.println("  " + country + " -> " + capital));

        // ── getOrDefault, putIfAbsent ─────────────────────────
        System.out.println("
=== Utility Methods ===");
        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("Apple", 10);
        System.out.println("getOrDefault(Mango, 0) : " + inventory.getOrDefault("Mango", 0));
        inventory.putIfAbsent("Apple", 999);  // won't update existing
        inventory.putIfAbsent("Mango", 5);   // adds new key
        System.out.println("After putIfAbsent: " + inventory);
    }
}
