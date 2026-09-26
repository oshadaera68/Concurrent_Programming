package Tutorials.Day1;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Counter {
    private int count;

    public Counter(int initialCount) {
        this.count = initialCount;
    }

    public synchronized void increment() throws InterruptedException {
        for (int i = 0; i < 5; i++) {
            Thread.sleep(100);
            count++;
            System.out.println(Thread.currentThread().getName() + " incremented counter to: " + count);
        }
    }
}
