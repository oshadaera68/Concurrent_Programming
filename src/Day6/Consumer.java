package Day6;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Consumer implements Runnable {
    FoodManager foodManager = new FoodManager();

    public Consumer(FoodManager foodManager) {
        this.foodManager = foodManager;
    }

    @Override
    public void run() {
        for (int i = 0; i <= 10; i++) {
            
        }
    }
}
