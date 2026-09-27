package Tutorials.Day1;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class CounterMain {
    public static void main(String[] args) {
        Counter counter = new Counter();

        Thread thread1 = new Thread(new DataProcessor(counter));
        Thread thread2 = new Thread(new ReportGenerator(counter));
        thread1.start();
        thread2.start();
    }
}
