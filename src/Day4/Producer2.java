package Day4;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Producer2 implements Runnable {
    private final FoodManager2 foodManager2;

    public Producer2(FoodManager2 foodManager2) {
        this.foodManager2 = foodManager2;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            foodManager2.put(i);
            System.out.println(Thread.currentThread().getName() + "produced " + i);
        }
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
