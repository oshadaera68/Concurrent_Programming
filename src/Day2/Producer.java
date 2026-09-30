package Day2;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Producer implements Runnable {
    SingleSlot singleSlot = new SingleSlot();

    public Producer(SingleSlot singleSlot) {
        this.singleSlot = singleSlot;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(Thread.currentThread().getName() + " " + i);
        }
    }
}
