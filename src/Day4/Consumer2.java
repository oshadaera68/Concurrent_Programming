package Day4;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Consumer2 implements Runnable {

    private FoodManager2 foodManager2;

    public Consumer2(FoodManager2 foodManager2) {
        this.foodManager2 = foodManager2;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            int value = foodManager2.get();
            System.out.println(Thread.currentThread().getName() + "Consumer " + value);
        }
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
