package Day4;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class DriverProgram {
    public static void main(String[] args) {
        FoodManager foodManager = new FoodManager();
        Producer producer = new Producer(foodManager);
        Consumer consumer = new Consumer(foodManager);
        Thread t1 = new Thread(producer, "Producer");
        Thread t2 = new Thread(consumer, "Consumer");
        t1.start();
        t2.start();

    }
}
