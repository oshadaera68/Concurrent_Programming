package Day1;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

// Extending the Pre-Build Class 'Thread' -> It located in java.lang package.
public class MyThread extends Thread {
    public MyThread() {
    }

    public MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + "-" + i);
        }
    }
}
