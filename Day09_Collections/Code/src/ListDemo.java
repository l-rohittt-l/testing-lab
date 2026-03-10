/**
 * Day 09 - List: ArrayList and LinkedList
 */
import java.util.*;

public class ListDemo {

    public static void main(String[] args) {

        // ── ArrayList ─────────────────────────────────────────
        System.out.println("=== ArrayList ===");
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Apple");        // duplicates allowed
        fruits.add(1, "Mango");    // insert at index 1
        System.out.println("List      : " + fruits);
        System.out.println("Get(2)    : " + fruits.get(2));
        System.out.println("Size      : " + fruits.size());
        System.out.println("Contains  : " + fruits.contains("Banana"));
        fruits.remove("Banana");
        System.out.println("After remove: " + fruits);
        Collections.sort(fruits);
        System.out.println("Sorted    : " + fruits);

        // ── LinkedList ────────────────────────────────────────
        System.out.println("
=== LinkedList (as Deque) ===");
        LinkedList<Integer> deque = new LinkedList<>();
        deque.addFirst(10);
        deque.addLast(20);
        deque.addFirst(5);
        System.out.println("Deque     : " + deque);
        System.out.println("peekFirst : " + deque.peekFirst());
        System.out.println("pollLast  : " + deque.pollLast());
        System.out.println("After poll: " + deque);
    }
}
