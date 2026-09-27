package Tutorials.Day1;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class DataProcessor extends Thread {
    private final Counter counter;

    public DataProcessor(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            counter.increment();

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
