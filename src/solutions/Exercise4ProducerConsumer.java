package solutions;

import java.util.LinkedList;
import java.util.Queue;

public class Exercise4ProducerConsumer {

    private final Queue<Integer> queue = new LinkedList<>();
    private final int CAPACITY = 5;

    public void produce(int value) {
        synchronized (this) {
            while (queue.size() == CAPACITY) {   // use while
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            queue.add(value);
            System.out.println("Produced: " + value);
            notifyAll();
        }
    }

    public void consume() {
        synchronized (this) {
            while (queue.isEmpty()) {            // use while
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            int value = queue.remove();
            System.out.println("Consumed: " + value);
            notifyAll();
        }
    }


    public Thread[] startDemo() {
        Runnable producerTask = () -> {
            int value = 0;
            while (value < 20) {
                produce(value);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                value++;
            }
        };

        Runnable consumerTask = () -> {
            int consumed = 0;
            while (consumed < 20) {
                consume();
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                consumed++;
            }
        };

        Thread producerThread = new Thread(producerTask, "Producer");
        Thread consumerThread = new Thread(consumerTask, "Consumer");

        producerThread.start();
        consumerThread.start();

        // Return them so main can join
        return new Thread[] { producerThread, consumerThread };
    }

    public static void main(String[] args) throws InterruptedException {
        Exercise4ProducerConsumer demo = new Exercise4ProducerConsumer();
        Thread[] threads = demo.startDemo();

        Thread producerThread = threads[0];
        Thread consumerThread = threads[1];

        // Wait for both to finish
        producerThread.join();
        consumerThread.join();

        System.out.println("Main: producer and consumer finished.");
    }
}
