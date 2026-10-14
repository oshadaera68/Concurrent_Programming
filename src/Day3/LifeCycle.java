package Day3;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class LifeCycle {
    static Object lock = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            int count = 0;
            for (long i = 1; i <= 100_000_000; i++) {
                count++;
            }
            System.out.println("Thread 1");
        }, "Thread 1");
        System.out.println("1 " + Thread.currentThread().getName() + " state is " + Thread.currentThread().getState());
        System.out.println("1 " + t1.getName() + " state is " + t1.getState());
        t1.start();
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("2 " + Thread.currentThread().getName() + " state is " + Thread.currentThread().getState());
        System.out.println("2 " + t1.getName() + " state is " + t1.getState());

        Thread t2 = new Thread(() -> {
            System.out.println("Thread 2");
        }, "Thread 2");
        System.out.println("3 " + t2.getState());
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("4 " + t2.getState());

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("4 " + t2.getState());
    }
}
