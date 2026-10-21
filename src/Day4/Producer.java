package Day4;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Producer implements Runnable {
    private final FoodManager foodManager;

    public Producer(FoodManager foodManager) {
        this.foodManager = foodManager;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(Thread.currentThread().getName() + " " + i);
        }
    }
}
