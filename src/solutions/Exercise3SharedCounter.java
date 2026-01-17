package solutions;

public class Exercise3SharedCounter {

    // Shared counter
    private int counter = 0;

    // TODO: 1) Implement increment() WITHOUT synchronized first
    //        Then later create a synchronized version to fix race condition
    /* public  void increment() {
         counter = counter + 1;
    }*/
    public synchronized void increment() {
          counter = counter + 1;
    }

    public static void main(String[] args) throws InterruptedException {
        Exercise3SharedCounter example = new Exercise3SharedCounter();
        Runnable t = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 100_000; i++) {
                    example.increment();
                }
            }
        };
        // TODO: 2) Create a Runnable that calls example.increment() many times (e.g. 100_000)
        // TODO: 3) Create 2 or 4 threads running that runnable
        Thread t1 = new Thread(t);
        Thread t2 = new Thread(t);
        // TODO: 4) Start all threads
        t1.start();
        t2.start();
        // TODO: 5) Join all threads
        t1.join();
        t2.join();
        // TODO: 6) Print expected value and actual example.counter
        System.out.println("Expected: " + (2 * 100_000));
        System.out.println("Actual: " + example.counter);
        // Run once WITHOUT synchronized, then add synchronized and run again.
    }
}
