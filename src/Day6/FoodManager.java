package Day6;

import java.util.concurrent.Semaphore;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class FoodManager {
    Semaphore spaceAvailable = new Semaphore(1, true);
    Semaphore foodAvailable = new Semaphore(0, true);
    private String slot;

    public void put(String food) throws InterruptedException {
        spaceAvailable.acquire();
        try {
            this.slot = food;
            System.out.println(Thread.currentThread().getName() +" Cooked" + food);
        } finally {
            foodAvailable.release();
        }

    }

    public String get() throws InterruptedException {
        foodAvailable.acquire();
        String collectedFood = null;
        try{
            collectedFood = slot;
            System.out.println(Thread.currentThread().getName() + " Consumed " + collectedFood);
        } finally {
            spaceAvailable.release();
        }
        return collectedFood;
    }

}
