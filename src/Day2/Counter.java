package Day2;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Counter {
    private static int count;

    public Counter() {
        this.count = 0;
    }

    public synchronized int incrementAndGet() {
        //count++;
        int newC = count;
        newC = newC + 1;
//        synchronized (this) {
//            count = newC;
//        }
        Counter.count = newC;
//        synchronized (Counter.class) {
//            Counter.count = newC;
//        }
        return count;
    }

    public synchronized int showCount() {
        return count;
    }
}
