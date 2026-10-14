package Day3;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Priority {
    public static void main(String[] args) {
        Thread[] threadSet = new Thread[10];
        for (int i = 0; i < 10; i++) {
            threadSet[i] = new Thread(() -> {
                System.out.println(Thread.currentThread().getName() + " is got " + Thread.currentThread().getPriority());
            }, "Thread " + (i));

            threadSet[i].setPriority(i+1);
        }
        threadSet[7].setPriority(Thread.MAX_PRIORITY);
        threadSet[3].setPriority(Thread.NORM_PRIORITY);
        for (int i = 0; i < 10; i++) {
            threadSet[i].start();
        }
    }
}
