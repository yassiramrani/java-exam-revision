package exercises;

public class Exercise3SharedCounter {

    // Shared counter
    private int counter = 0;

    // TODO: 1) Implement increment() method
    // First, implement it WITHOUT 'synchronized' to see the race condition.
    // Later, add 'synchronized' to fix it.
    public void increment() {
        // logic: counter = counter + 1
    }

    public static void main(String[] args) throws InterruptedException {
        Exercise3SharedCounter example = new Exercise3SharedCounter();

        // TODO: 2) Create a Runnable that calls example.increment() many times (e.g.
        // 100_000)

        // TODO: 3) Create 2 threads running that runnable

        // TODO: 4) Start both threads

        // TODO: 5) Join both threads (wait for them to finish)

        // TODO: 6) Print expected value (2 * 100_000) and actual example.counter
        // Check if they match!
    }
}
