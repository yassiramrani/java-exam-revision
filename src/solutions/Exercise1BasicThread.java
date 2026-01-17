package solutions;

public class Exercise1BasicThread  extends Thread{

    // TODO: 1) Make this class extend Thread
    //done

    // TODO: 2) Add a constructor that takes a String name and passes it to super(name)
    public Exercise1BasicThread(String name) {
        super(name);
    }
    // TODO: 3) Override run() to:
    @Override
    //      - loop from 1 to 5
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName()+" -> " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    //      - print: Thread.currentThread().getName() + " -> " + i
    //done
    //      - sleep 500ms in each iteration (handle InterruptedException)
    //done

    public static void main(String[] args) {
        // TODO: 4) Create two thread objects with different names
        Exercise1BasicThread t1= new Exercise1BasicThread("thread 1");
        Exercise1BasicThread t2= new Exercise1BasicThread("Thread 2");
        // TODO: 5) Start both threads
        t1.start();
        t2.start();
        // TODO: 6) From main, also print: "Main finished"
        System.out.println("Main finished");
    }
}
