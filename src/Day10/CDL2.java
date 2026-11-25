package Day10;

import java.util.concurrent.CountDownLatch;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class CDL2 {
    public static void main(String[] args) {
        CountDownLatch latch = new CountDownLatch(2);
        Thread t1 = new Thread(() -> {
            System.out.println("Proposal Marking");
            latch.countDown();
        });
        Thread t2 = new Thread(() -> {
            System.out.println("Ethics form Marking");
            latch.countDown();
        });
    }
}
