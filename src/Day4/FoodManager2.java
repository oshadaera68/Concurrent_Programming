package Day4;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class FoodManager2 {
    private final int[] buffer;
    private int count;
    private int putIndex;
    private int getIndex;
    private int capacity;

    public FoodManager2(int capacity) {
        this.buffer = new int[capacity];
        this.count = 0;
        this.getIndex = 0;
        this.putIndex = 0;
    }

    public synchronized void put(int value) {
        while (count == buffer.length) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        this.buffer[putIndex] = value;
        putIndex = (putIndex + 1) % buffer.length;
        count++;
        notifyAll();
    }

    public synchronized int get(){
        while(count==0){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        int value = buffer[getIndex];
        getIndex=(getIndex+1)%buffer.length;
        count--;
        notifyAll();
        return value;
    }
}
