package exercises;

import java.util.LinkedList;
import java.util.Queue;

public class Exercise4ProducerConsumer {

    private final Queue<Integer> queue = new LinkedList<>();
    private final int CAPACITY = 5;

    // TODO: 1) Implement produce method using synchronized, wait, notifyAll
    public void produce(int value) {
        // - if queue is full, wait
        // - add value to queue
        // - print "Produced: " + value
        // - notify all
    }

    // TODO: 2) Implement consume method using synchronized, wait, notifyAll
    public void consume() {
        // - if queue is empty, wait
        // - remove value from queue
        // - print "Consumed: " + value
        // - notify all
    }

    // Returns array of Threads so main can join them
    public Thread[] startDemo() {
        // TODO: 3) Create Producer Runnable
        // - produce 0 to 19
        // - sleep 200ms

        // TODO: 4) Create Consumer Runnable
        // - consume 20 times
        // - sleep 300ms

        // TODO: 5) Create and start threads "Producer" and "Consumer"

        // return new Thread[] { producerThread, consumerThread };
        return null; // temporary
    }

    public static void main(String[] args) throws InterruptedException {
        Exercise4ProducerConsumer demo = new Exercise4ProducerConsumer();
        Thread[] threads = demo.startDemo();

        if (threads != null) {
            // TODO: 6) Join threads
        }
    }
}
