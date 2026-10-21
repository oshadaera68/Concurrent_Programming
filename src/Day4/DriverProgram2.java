package Day4;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class DriverProgram2 {
    public static void main(String[] args) {
        FoodManager2 foodManager2 = new FoodManager2(3);
        Producer2 producer2 = new Producer2(foodManager2);
        Consumer2 consumer2 = new Consumer2(foodManager2);
        Thread producerThread = new Thread(producer2, "Producer");
        Thread consumerThread = new Thread(consumer2, "Consumer");
        producerThread.start();
        consumerThread.start();
    }
}
