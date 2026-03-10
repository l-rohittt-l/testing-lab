/**
 * Day 07 - Thread using Runnable interface
 */
public class NumberPrinter implements Runnable {

    private String threadName;
    private int start, end;

    public NumberPrinter(String threadName, int start, int end) {
        this.threadName = threadName;
        this.start = start;
        this.end   = end;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++) {
            System.out.println(threadName + " -> " + i);
            try {
                Thread.sleep(100); // simulate work
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted.");
                Thread.currentThread().interrupt();
            }
        }
        System.out.println(threadName + " finished.");
    }
}
