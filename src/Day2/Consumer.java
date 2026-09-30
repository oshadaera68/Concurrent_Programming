package Day2;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Consumer implements Runnable{

    SingleSlot singleSlot = new SingleSlot();

    public Consumer(SingleSlot singleSlot) {
        this.singleSlot = singleSlot;
    }

    @Override
    public void run() {
        for (int i = 0; i <= 10; i++) {
            System.out.println(Thread.currentThread().getName() + " " + i);
        }
    }
}
