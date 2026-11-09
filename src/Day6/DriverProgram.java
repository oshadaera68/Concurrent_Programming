package Day6;

import java.util.concurrent.Semaphore;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class DriverProgram {
    public static void main(String[] args) {
        Semaphore semaphore = new Semaphore(10, true);
        System.out.println(semaphore.availablePermits());

        try {
            semaphore.acquire();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(semaphore.availablePermits());
        semaphore.release();
        System.out.println(semaphore.availablePermits());
    }
}
