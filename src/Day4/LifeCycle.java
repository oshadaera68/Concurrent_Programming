package Day4;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class LifeCycle {
    static Object lock = new Object();

    public static void main(String[] args) {
        Thread test = new Thread(() -> {
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            synchronized (lock) {
                Thread helper = new Thread(() -> {
                    try {
                        Thread.sleep(300);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }, "Helper");
                helper.start();
                try {
                    helper.join();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Test");

        // new state
        System.out.println("New " + test.getState());
        test.start();
        System.out.println("Runnable " + test.getState());
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Timed Waiting " + test.getState());
        try {
            Thread.sleep(250);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        synchronized (lock) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Blocked " + test.getState());
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Waiting " + test.getState());
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            try {
                test.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Terminated " + test.getState());
        }

    }
}
