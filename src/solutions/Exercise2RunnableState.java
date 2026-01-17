package solutions;

public class Exercise2RunnableState implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Running in " + Thread.currentThread().getName());
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        Exercise2RunnableState runnable = new Exercise2RunnableState();
        Thread t1 = new Thread(runnable, "Worker-1");

        // BEFORE start: should be NEW
        System.out.println("Before start: " + t1.getState());

        t1.start();

        // While thread is not TERMINATED, print its state
        while (t1.getState() != Thread.State.TERMINATED) {
            System.out.println("Current state: " + t1.getState());
            try {
                Thread.sleep(200); // sleep main thread
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        // After it finishes: TERMINATED
        System.out.println("Final state: " + t1.getState());
    }
}
