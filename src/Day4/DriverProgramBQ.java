package Day4;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class DriverProgramBQ {
    public static void main(String[] args) {
        BlockingQueue<Integer> foodManager = new ArrayBlockingQueue<>(1);
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    System.out.println(Thread.currentThread().getName() + " is produced " + i);
                    foodManager.put(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                int value = 0;
                try {
                     value = foodManager.take();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName() + " is consumed " + value);
            }
        }, "Consumer");
        producer.start();
        consumer.start();
    }
}
