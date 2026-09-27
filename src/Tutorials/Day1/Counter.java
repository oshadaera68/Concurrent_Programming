package Tutorials.Day1;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Counter {
    private int count = 0;


    public synchronized int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public synchronized void increment() {
        System.out.println(Thread.currentThread().getName() + " Before " + count);
        count++;
        System.out.println(Thread.currentThread().getName() + " After " + count);
    }
}
