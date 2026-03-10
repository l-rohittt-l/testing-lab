/**
 * Day 07 - Shared counter demonstrating synchronization
 */
public class Counter {

    private int count = 0;

    // synchronized ensures only one thread runs this at a time
    public synchronized void increment() {
        count++;
    }

    public int getCount() { return count; }
}
