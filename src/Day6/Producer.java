package Day6;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Producer implements Runnable {
    FoodManager foodManager = new FoodManager();
    public Producer(FoodManager foodManager) {
        this.foodManager = foodManager;
    }
    @Override
    public void run() {
        for (int i = 0; i <= 10; i++) {
            try {
                System.out.println(Thread.currentThread().getName() + " is Producing");
                foodManager.put("Food" + i);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
