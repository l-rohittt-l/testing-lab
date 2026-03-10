/**
 * Day 07 - Multithreading Demo (main class)
 */
public class MultithreadingDemo {

    public static void main(String[] args) throws InterruptedException {

        // ── Creating threads with Runnable ────────────────────
        System.out.println("=== Runnable Threads ===");
        Thread t1 = new Thread(new NumberPrinter("Thread-A", 1, 3));
        Thread t2 = new Thread(new NumberPrinter("Thread-B", 1, 3));
        t1.start();
        t2.start();
        t1.join(); // wait for t1 to finish
        t2.join(); // wait for t2 to finish

        // ── Lambda Runnable (Java 8+) ─────────────────────────
        System.out.println("
=== Lambda Thread ===");
        Thread t3 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Lambda thread: " + i);
            }
        });
        t3.start();
        t3.join();

        // ── Synchronized Counter ──────────────────────────────
        System.out.println("
=== Synchronized Counter (10 threads, each +100) ===");
        Counter counter = new Counter();
        Thread[] threads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 100; j++) counter.increment();
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        System.out.println("Expected: 1000 | Actual: " + counter.getCount());

        // ── Producer-Consumer ─────────────────────────────────
        System.out.println("
=== Producer-Consumer ===");
        ProducerConsumer pc = new ProducerConsumer();
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                try { pc.produce(i); } catch (InterruptedException ignored) {}
            }
        });
        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                try { pc.consume(); } catch (InterruptedException ignored) {}
            }
        });
        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        System.out.println("
All threads completed.");
    }
}
