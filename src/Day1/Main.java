package Day1;

import java.math.BigDecimal;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/
public class Main {


    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName()); //Output the current Thread
        Thread thread1 = new MyThread(); // extending thread class without constructor
        thread1.start();
        //thread1.run(); // everything runs in the main thread. but start method is running the current called thread.

        Thread thread2 = new MyThread("MyThread"); // extending thread class with constructor
        thread2.start(); // order of thread execution is different because it decided for the os or JVM.
        //thread2.run();

        Thread thread3 = new Thread(new MyRunnable()); // implementing Runnable interface
        thread3.start();

        Thread thread4 = new Thread(new MyRunnable(), "MyRunnable"); // implementing Runnable interface with constructor
        thread4.start();

        //Lambda Expression with thread
        Thread lambda = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName() + "-" + i);
            }
        }, "Lambda Thread");
        lambda.start();

        // Anonymous Class with Thread class
        Thread anoThread = new Thread("Anonymous Thread") {
            @Override
            public void run() {
                System.out.println(Thread.currentThread().getName());
            }
        };
        anoThread.start();

        // Anonymous Class with Runnable interface
        Thread anoRunnable = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println(Thread.currentThread().getName());
            }
        }, "Anonymous Thread");
        anoRunnable.start();
    }

}
