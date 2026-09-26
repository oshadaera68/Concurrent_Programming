package Tutorials.Day1;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Main {
    public static void main(String[] args) {
        //Q2
        System.out.println("Extend");
        Thread numberThread = new NumberThread();
        numberThread.start();

        //Q3
        System.out.println("Runnable");
        Thread newThread = new Thread(new NumberRunnable());
        newThread.start();

        System.out.println("Lambda");
        Thread lambda = new Thread(() -> {
            for (int i = 0; i <= 10; i++) {
                System.out.println(Thread.currentThread().getName()+"-"+i);
            }
        }, "Lambda Thread");
        lambda.start();

        Thread anoThread = new Thread("Anonymous Thread") {
            @Override
            public void run() {
                for (int i = 0; i <= 10; i++) {
                    System.out.println(Thread.currentThread().getName()+"-"+i);
                }
            }
        };
        anoThread.start();

        System.out.println("Anonymous Runnable");
        Thread anoRunnable = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i <= 10; i++) {
                    System.out.println(Thread.currentThread().getName()+"-"+i);
                }
            }
        }, "Anonymous Thread");
        anoRunnable.start();
    }
}
