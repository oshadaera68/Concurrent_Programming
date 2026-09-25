package Day1;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class MyRunnable implements Runnable{

    public MyRunnable() {
    }

    public MyRunnable(String name) {
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + "-" + i);
        }
    }
}
