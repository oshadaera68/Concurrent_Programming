package Day2;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Counter {
    private int count;

    public Counter() {
        this.count = 0;
    }

    public synchronized int incrementAndGet() {
        //count++;
        int newC = this.count;
        newC = newC + 1;
        this.count = newC;
        return count;
    }

    public synchronized int showCount() {
        return count;
    }
}
