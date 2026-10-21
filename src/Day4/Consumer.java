package Day4;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Consumer implements Runnable {

    private final FoodManager foodManager;

    public Consumer(FoodManager foodManager) {
        this.foodManager = foodManager;
    }

    @Override
    public void run() {
        int food = 0;
        for (int i = 1; i <= 10; i++) {
            food = foodManager.get(i);
            System.out.println(Thread.currentThread().getName() + " " + food);
        }
    }
}
