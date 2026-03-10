/**
 * Day 07 - Producer-Consumer using wait() and notify()
 * Demonstrates inter-thread communication
 */
public class ProducerConsumer {

    private int data;
    private boolean hasData = false;

    // Producer: puts data, then waits for consumer
    public synchronized void produce(int value) throws InterruptedException {
        while (hasData) {
            wait(); // wait until consumer takes data
        }
        data    = value;
        hasData = true;
        System.out.println("Produced: " + value);
        notify(); // wake up consumer
    }

    // Consumer: takes data, then notifies producer
    public synchronized int consume() throws InterruptedException {
        while (!hasData) {
            wait(); // wait until producer provides data
        }
        hasData = false;
        System.out.println("Consumed: " + data);
        notify(); // wake up producer
        return data;
    }
}
